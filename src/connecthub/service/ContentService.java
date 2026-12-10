package connecthub.service;

import connecthub.event.DomainEvent;
import connecthub.event.EventBus;
import connecthub.model.Comment;
import connecthub.model.Content;
import connecthub.model.Group;
import connecthub.model.GroupRole;
import connecthub.model.Post;
import connecthub.model.Story;
import connecthub.persistence.Repository;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/** Posts (personal and group), stories and the news feed. */
public class ContentService {

    private static final Comparator<Content> NEWEST_FIRST =
            Comparator.comparing(Content::getCreatedAt).reversed();

    private final Repository<Post> posts;
    private final Repository<Story> stories;
    private final Repository<Comment> comments;
    private final FriendService friends;
    private final GroupService groups;
    private final EventBus events;

    public ContentService(Repository<Post> posts, Repository<Story> stories, Repository<Comment> comments,
                          FriendService friends, GroupService groups, EventBus events) {
        this.posts = posts;
        this.stories = stories;
        this.comments = comments;
        this.friends = friends;
        this.groups = groups;
        this.events = events;
        events.subscribe(DomainEvent.GroupDeleted.class, e -> {
            Set<Long> removed = posts.findWhere(p -> p.belongsTo(e.groupId())).stream()
                    .map(Post::getId).collect(Collectors.toSet());
            posts.deleteWhere(p -> removed.contains(p.getId()));
            comments.deleteWhere(c -> removed.contains(c.getPostId()));
        });
    }

    // ---- creating --------------------------------------------------------

    public Post createPost(long authorId, String text, String imagePath) {
        Validation.content(text, imagePath);
        return posts.save(Post.personal(authorId, text, imagePath));
    }

    public Post createGroupPost(long authorId, long groupId, String text, String imagePath) {
        Validation.content(text, imagePath);
        Validation.require(groups.get(groupId).isMember(authorId), "Join the group to post in it.");
        Post post = posts.save(Post.inGroup(authorId, groupId, text, imagePath));
        events.publish(new DomainEvent.GroupPostCreated(groupId, post.getId(), authorId));
        return post;
    }

    public Story createStory(long authorId, String text, String imagePath) {
        Validation.content(text, imagePath);
        return stories.save(new Story(authorId, text, imagePath));
    }

    // ---- reading ---------------------------------------------------------

    /** Your own and your friends' posts, plus posts from your groups, newest first. */
    public List<Post> newsFeed(long userId) {
        Set<Long> authors = new HashSet<>(friends.friendIds(userId));
        authors.add(userId);
        Set<Long> myGroups = groups.groupsOf(userId).stream().map(Group::getId).collect(Collectors.toSet());
        return posts.findWhere(p -> p.isGroupPost()
                        ? myGroups.contains(p.getGroupId())
                        : authors.contains(p.getAuthorId())).stream()
                .filter(p -> !friends.isBlockedEitherWay(userId, p.getAuthorId()))
                .sorted(NEWEST_FIRST)
                .toList();
    }

    public List<Post> postsBy(long userId) {
        return posts.findWhere(p -> !p.isGroupPost() && p.isAuthoredBy(userId)).stream()
                .sorted(NEWEST_FIRST).toList();
    }

    public List<Post> groupPosts(long groupId) {
        return posts.findWhere(p -> p.belongsTo(groupId)).stream().sorted(NEWEST_FIRST).toList();
    }

    /** Active stories from you and your friends, newest first. */
    public List<Story> activeStories(long userId) {
        Set<Long> authors = new HashSet<>(friends.friendIds(userId));
        authors.add(userId);
        LocalDateTime now = LocalDateTime.now();
        return stories.findWhere(s -> authors.contains(s.getAuthorId()) && !s.isExpired(now)).stream()
                .sorted(NEWEST_FIRST).toList();
    }

    public int purgeExpiredStories() {
        LocalDateTime now = LocalDateTime.now();
        return stories.deleteWhere(s -> s.isExpired(now));
    }

    // ---- editing ---------------------------------------------------------

    /** Authors can always edit; group admins can moderate group posts. */
    public boolean canModify(long actorId, Post post) {
        if (post.isAuthoredBy(actorId)) return true;
        return post.isGroupPost() && groups.roleOf(post.getGroupId(), actorId)
                .map(GroupRole::canModeratePosts).orElse(false);
    }

    public void editPost(long actorId, long postId, String newText) {
        Post post = requirePost(postId);
        Validation.require(canModify(actorId, post), "You can't edit this post.");
        Validation.content(newText, post.getImagePath());
        post.edit(newText);
        posts.save(post);
    }

    public void deletePost(long actorId, long postId) {
        Post post = requirePost(postId);
        Validation.require(canModify(actorId, post), "You can't delete this post.");
        posts.delete(postId);
        comments.deleteWhere(c -> c.isOn(postId));
    }

    // ---- comments --------------------------------------------------------

    /** Personal posts are visible to the author and their friends; group posts to group members. */
    public boolean canView(long viewerId, Post post) {
        if (friends.isBlockedEitherWay(viewerId, post.getAuthorId())) return false;
        if (post.isGroupPost()) return groups.roleOf(post.getGroupId(), viewerId).isPresent();
        return post.isAuthoredBy(viewerId) || friends.areFriends(viewerId, post.getAuthorId());
    }

    public Comment addComment(long authorId, long postId, String text) {
        Post post = requirePost(postId);
        Validation.require(canView(authorId, post), "You can't comment on this post.");
        String body = Validation.nonBlank(text, "Comment");
        Validation.require(body.length() <= 500, "Comments are limited to 500 characters.");
        Comment comment = comments.save(new Comment(postId, authorId, body));
        events.publish(new DomainEvent.CommentAdded(postId, comment.getId(), authorId,
                post.getAuthorId(), post.getGroupId()));
        return comment;
    }

    /** Comments on a post, oldest first, hiding anyone blocked either way. */
    public List<Comment> commentsOn(long viewerId, long postId) {
        return comments.findWhere(c -> c.isOn(postId)).stream()
                .filter(c -> !friends.isBlockedEitherWay(viewerId, c.getAuthorId()))
                .sorted(Comparator.comparing(Content::getCreatedAt))
                .toList();
    }

    public int commentCount(long viewerId, long postId) {
        return commentsOn(viewerId, postId).size();
    }

    /** The comment's author, the post's author, or a group moderator can delete a comment. */
    public boolean canDeleteComment(long actorId, Comment comment) {
        if (comment.isAuthoredBy(actorId)) return true;
        return posts.findById(comment.getPostId()).map(p -> canModify(actorId, p)).orElse(false);
    }

    public void deleteComment(long actorId, long commentId) {
        Comment comment = comments.findById(commentId)
                .orElseThrow(() -> new ServiceException("This comment no longer exists."));
        Validation.require(canDeleteComment(actorId, comment), "You can't delete this comment.");
        comments.delete(commentId);
    }

    public void deleteStory(long actorId, long storyId) {
        Story story = stories.findById(storyId).orElseThrow(() -> new ServiceException("Story not found."));
        Validation.require(story.isAuthoredBy(actorId), "You can only delete your own stories.");
        stories.delete(storyId);
    }

    private Post requirePost(long postId) {
        return posts.findById(postId).orElseThrow(() -> new ServiceException("This post no longer exists."));
    }
}

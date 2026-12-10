package connecthub;

import connecthub.event.EventBus;
import connecthub.model.Block;
import connecthub.model.Comment;
import connecthub.model.FriendRequest;
import connecthub.model.Friendship;
import connecthub.model.Group;
import connecthub.model.JoinRequest;
import connecthub.model.Notification;
import connecthub.model.Post;
import connecthub.model.Profile;
import connecthub.model.Story;
import connecthub.model.User;
import connecthub.persistence.JsonFileRepository;
import connecthub.persistence.MediaStore;
import connecthub.persistence.Repository;
import connecthub.security.SaltedSha256Hasher;
import connecthub.service.AuthService;
import connecthub.service.ContentService;
import connecthub.service.FriendService;
import connecthub.service.GroupService;
import connecthub.service.NotificationFactory;
import connecthub.service.NotificationService;
import connecthub.service.UserService;

import java.nio.file.Path;

/**
 * Composition root: the only place that creates concrete classes and wires
 * them together. Everything else receives its dependencies through constructors.
 */
public final class AppContext {

    private final AuthService auth;
    private final UserService users;
    private final FriendService friends;
    private final GroupService groups;
    private final ContentService content;
    private final NotificationService notifications;
    private final MediaStore media;

    private AppContext(Path dataDir) {
        Repository<User> userRepo = repo(dataDir, "users.json", User.class);
        Repository<Profile> profileRepo = repo(dataDir, "profiles.json", Profile.class);
        Repository<Group> groupRepo = repo(dataDir, "groups.json", Group.class);

        EventBus events = new EventBus();
        this.media = new MediaStore(dataDir);
        this.notifications = new NotificationService(repo(dataDir, "notifications.json", Notification.class),
                new NotificationFactory(userRepo, groupRepo), events);
        this.auth = new AuthService(userRepo, profileRepo, new SaltedSha256Hasher());
        this.friends = new FriendService(userRepo,
                repo(dataDir, "friendships.json", Friendship.class),
                repo(dataDir, "friend_requests.json", FriendRequest.class),
                repo(dataDir, "blocks.json", Block.class),
                events);
        this.users = new UserService(userRepo, profileRepo, friends);
        this.groups = new GroupService(groupRepo, repo(dataDir, "join_requests.json", JoinRequest.class), friends, events);
        this.content = new ContentService(repo(dataDir, "posts.json", Post.class),
                repo(dataDir, "stories.json", Story.class), repo(dataDir, "comments.json", Comment.class),
                friends, groups, events);
    }

    public static AppContext create(Path dataDir) {
        return new AppContext(dataDir);
    }

    private static <T extends connecthub.model.Entity> Repository<T> repo(Path dir, String file, Class<T> type) {
        return new JsonFileRepository<>(dir.resolve(file), type);
    }

    public AuthService auth() { return auth; }
    public UserService users() { return users; }
    public FriendService friends() { return friends; }
    public GroupService groups() { return groups; }
    public ContentService content() { return content; }
    public NotificationService notifications() { return notifications; }
    public MediaStore media() { return media; }
}

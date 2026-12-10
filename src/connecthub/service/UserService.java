package connecthub.service;

import connecthub.model.Profile;
import connecthub.model.User;
import connecthub.persistence.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** Looking up users, searching, and editing profiles. */
public class UserService {

    private final Repository<User> users;
    private final Repository<Profile> profiles;
    private final FriendService friends;

    public UserService(Repository<User> users, Repository<Profile> profiles, FriendService friends) {
        this.users = users;
        this.profiles = profiles;
        this.friends = friends;
    }

    public Optional<User> find(long userId) {
        return users.findById(userId);
    }

    public User get(long userId) {
        return users.findById(userId).orElseThrow(() -> new ServiceException("User not found."));
    }

    public String nameOf(long userId) {
        return find(userId).map(User::getUsername).orElse("Deleted user");
    }

    /** Users whose name contains the query, hiding the viewer and anyone blocked either way. */
    public List<User> search(long viewerId, String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty()) return List.of();
        return users.findWhere(u -> u.getId() != viewerId
                        && u.getUsername().toLowerCase(Locale.ROOT).contains(q)
                        && !friends.isBlockedEitherWay(viewerId, u.getId())).stream()
                .sorted(Comparator.comparing((User u) -> !u.getUsername().toLowerCase(Locale.ROOT).startsWith(q))
                        .thenComparing(User::getUsername, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public Profile profileOf(long userId) {
        return profiles.findById(userId).orElseGet(() -> Profile.defaultFor(userId));
    }

    public void updateBio(long userId, String bio) {
        Validation.require(bio == null || bio.length() <= 300, "Bio is limited to 300 characters.");
        Profile p = profileOf(userId);
        p.changeBio(bio);
        profiles.save(p);
    }

    public void updatePhoto(long userId, String path) {
        Profile p = profileOf(userId);
        p.changePhoto(path);
        profiles.save(p);
    }

    public void updateCover(long userId, String path) {
        Profile p = profileOf(userId);
        p.changeCover(path);
        profiles.save(p);
    }
}

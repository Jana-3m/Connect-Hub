# Connect Hub

A desktop social network built with Java Swing. You can make an account, add friends, post, share stories that disappear after a day, join groups and get notified when stuff happens. Everything is saved locally as JSON, so there's no server or database to set up.

## Features

**Accounts**
- Sign up with email, username, password and date of birth. Each field is checked: the email has to be valid, the username unique, the password at least 6 characters, and you have to be 13+.
- Log in with your email or your username.
- Passwords are salted and hashed, never stored as plain text.
- Online / offline status updates when you log in or out.

**Profile**
- Profile photo, cover photo and bio.
- Change your password.
- Shows your posts and your friends list.

**Friends**
- Send, cancel, accept and decline friend requests.
- Unfriend people.
- Block and unblock. Blocking someone unfriends them, and you stop seeing each other in search, posts and comments.
- "People you may know", sorted by mutual friends.

**Posts, stories and comments**
- Posts with text, an image, or both. You can edit and delete your own.
- Stories that disappear after 24 hours.
- Comments on posts, with a notification to the post's owner.
- A news feed with your posts, your friends' posts and posts from your groups, newest first.

**Groups**
- Create a group with a name, description and photo.
- People request to join and admins approve or decline.
- Three roles: primary admin, admin and member.
  - Admins can approve requests, remove members and edit or delete any post in the group.
  - The primary admin can also promote and demote people, hand the group over to someone else, or delete it.
- Group suggestions based on which groups your friends are in.

**Search & notifications**
- Search people and groups, then add, accept, block, join or leave right from the results.
- Notifications for friend requests, accepted requests, join requests, being added to a group, role changes, new group posts and comments.
- You can accept or decline a friend request straight from the notification.
- The notification count updates every few seconds. Open the app twice and log in as two different users to watch it update.

## Running it (IntelliJ)

1. **File → Open** and pick the project folder.
2. If `src` isn't blue (marked as a source folder), right-click it → **Mark Directory as → Sources Root**.
3. Right-click the `lib` folder → **Add as Library…** → OK. These are the Jackson jars used to read and write the JSON files.
4. Check **File → Project Structure → Project** and make sure the SDK is **Java 17 or newer**.
5. Open `src/connecthub/Main.java` and hit run.

The app reads and writes the `data/` folder relative to the working directory. IntelliJ uses the project folder as the working directory by default, so it just works. If you ever change that, pass the data folder path as a program argument.

### Without an IDE

```
javac -d out -cp "lib/*" $(find src -name "*.java")
java -cp "out:lib/*" connecthub.Main
```

(on Windows use `;` instead of `:` in the classpath)

## Test accounts

`data/` already has some users from when we were testing, but their passwords were never written down. The easiest way to start is to sign up for a new account. Images you upload get copied into `data/media/`, so they still show up on someone else's laptop.

## How the code is organized

```
src/connecthub
├── Main.java           starts the app
├── AppContext.java     creates every object and connects them (the only place that uses "new" for services)
├── model/              the data: User, Post, Story, Comment, Group, GroupRole, Notification, ...
├── persistence/        saving/loading: Repository interface, JsonFileRepository, MediaStore for images
├── security/           password hashing
├── event/              DomainEvent + EventBus
├── service/            the actual logic: auth, users, friends, groups, content, notifications
└── ui/                 Swing screens (views/), dialogs (dialogs/) and reusable widgets (components/)
```

The UI only talks to the services, the services only talk to repositories, and nothing outside `ui/` imports Swing. When a rule is broken (wrong password, not an admin, and so on), the service throws a `ServiceException` and the UI shows its message.

### OOP / SOLID / design patterns we used

- **Repository:** `Repository<T>` is an interface and `JsonFileRepository<T>` implements it. One generic class handles saving every type, and the services don't know the data is JSON.
- **Strategy:** `PasswordHasher` is an interface, so the hashing algorithm can be swapped without touching login code.
- **Observer:** services publish events (`FriendRequestSent`, `CommentAdded`, `GroupDeleted`, ...) on the `EventBus`. Notifications and cleanup listen for them, so `FriendService` never calls notification code directly.
- **Factory:** `NotificationFactory` turns an event into the right notifications with the right message and recipients.
- **Template method:** `ViewPanel` and `FormDialog` handle the shared layout and error handling, and each screen only fills in `refresh()` or `submit()`.
- **Inheritance:** `Post`, `Story` and `Comment` extend `Content`. `Friendship`, `FriendRequest` and `Block` extend `UserPair`.
- **Encapsulation:** `Group` doesn't expose a modifiable member list, and it makes sure there's exactly one primary admin.
- **Open/closed:** each `GroupRole` knows its own permissions (`canManageMembers()`, `canChangeRoles()`, ...), so there are no `"Admin".equals(role)` checks scattered around.
- **Single responsibility:** each service does one job.
- **Dependency inversion:** services get their dependencies through constructors, and screens use the `Navigator` interface instead of the main window class.
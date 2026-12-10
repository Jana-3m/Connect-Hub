package connecthub.service;

/** How the viewing user relates to another user. Drives which actions the UI offers. */
public enum Relationship {
    SELF,
    FRIENDS,
    REQUEST_SENT,
    REQUEST_RECEIVED,
    BLOCKED,
    BLOCKED_BY,
    NONE
}

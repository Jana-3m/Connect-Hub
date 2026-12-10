package connecthub.model;

/**
 * Base class for everything that is persisted with a numeric identity.
 * The repository assigns the id on first save.
 */
public abstract class Entity {

    private long id;

    public long getId() {
        return id;
    }

    /** Called by the persistence layer only. */
    public void assignId(long id) {
        if (this.id != 0 && this.id != id) {
            throw new IllegalStateException("Entity id is already assigned");
        }
        this.id = id;
    }

    public boolean isNew() {
        return id == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entity other = (Entity) o;
        return id != 0 && id == other.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}

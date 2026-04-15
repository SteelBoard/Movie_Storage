package store.moviestorage.entity;

public enum Status {
    PLANED,
    IN_PROCESS,
    FINISHED;

    @Override
    public String toString() {
        return this.name();
    }
}

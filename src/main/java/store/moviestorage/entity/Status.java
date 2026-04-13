package store.moviestorage.entity;

public enum Status {
    PLANED,
    IN_PROCESS,
    FINISHED;

    public static Status valueOf(Status status) {
        return switch (status) {
            case PLANED -> Status.PLANED;
            case IN_PROCESS -> Status.IN_PROCESS;
            case FINISHED -> Status.FINISHED;
        };
    }

    @Override
    public String toString() {
        return switch (this) {
            case PLANED -> "PLANED";
            case IN_PROCESS -> "IN_PROCESS";
            case FINISHED -> "FINISHED";
        };
    }
}

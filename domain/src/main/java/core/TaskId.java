package core;

import java.util.Objects;

public final class TaskId {
    private final String value;

    public TaskId(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("TaskId empty");
        this.value = value;
    }

    public String value() { return value; }

    @Override public boolean equals(Object o) {
        return (o instanceof TaskId other) && Objects.equals(this.value, other.value);
    }
    @Override public int hashCode() { return Objects.hash(value); }
    @Override public String toString() { return value; }
}

package core;

import java.time.Duration;
import java.time.Instant;

public final class TimeEntry {
    public enum Source { TIMER, MANUAL }

    private final TaskId taskId;
    private final Instant start;
    private final Instant end;
    private final Duration duration;
    private final Source source;

    private TimeEntry(TaskId taskId, Instant start, Instant end, Source source) {
        if (taskId == null) throw new IllegalArgumentException("taskId null");
        if (start == null || end == null) throw new IllegalArgumentException("time null");
        if (end.isBefore(start)) throw new IllegalArgumentException("end < start");
        this.taskId = taskId;
        this.start = start;
        this.end = end;
        this.duration = Duration.between(start, end);
        this.source = source == null ? Source.MANUAL : source;
    }

    public static TimeEntry of(TaskId taskId, Instant start, Instant end, Source source) {
        return new TimeEntry(taskId, start, end, source);
    }

    public TaskId taskId() { return taskId; }
    public Instant start() { return start; }
    public Instant end() { return end; }
    public Duration duration() { return duration; }
    public Source source() { return source; }
}

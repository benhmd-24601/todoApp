package core;

import java.time.Instant;
import java.util.Optional;

public final class TimerSession {
    private final TaskId taskId;
    private final Instant start;
    private Instant end; // null while running

    private TimerSession(TaskId taskId, Instant start) {
        this.taskId = taskId;
        this.start = start;
    }

    public static TimerSession start(TaskId taskId, Instant now) {
        if (taskId == null) throw new IllegalArgumentException("taskId null");
        if (now == null) throw new IllegalArgumentException("now null");
        return new TimerSession(taskId, now);
    }

    public TimeEntry stop(Instant now) {
        if (end != null) throw new IllegalStateException("Already stopped");
        end = now;
        return TimeEntry.of(taskId, start, end, TimeEntry.Source.TIMER);
    }

    public TaskId taskId() { return taskId; }
    public Instant start() { return start; }
    public Optional<Instant> end() { return Optional.ofNullable(end); }
    public boolean isRunning() { return end == null; }
}

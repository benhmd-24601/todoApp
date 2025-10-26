package usecase;

import core.TaskId;
import core.TimeEntry;
import core.ports.TimeEntryRepo;

import java.time.Instant;

public final class AddManualTime {
    public record Command(String taskId, Instant start, Instant end) {}

    private final TimeEntryRepo entries;

    public AddManualTime(TimeEntryRepo entries) { this.entries = entries; }

    public void handle(Command cmd) {
        entries.save(TimeEntry.of(new TaskId(cmd.taskId()), cmd.start(), cmd.end(), TimeEntry.Source.MANUAL));
    }
}

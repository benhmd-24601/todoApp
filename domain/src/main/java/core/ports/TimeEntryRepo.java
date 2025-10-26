package core.ports;

import core.TaskId;
import core.TimeEntry;

import java.time.Instant;
import java.util.List;

public interface TimeEntryRepo {
    void save(TimeEntry entry);
    List<TimeEntry> findForTask(TaskId taskId);
    List<TimeEntry> findBetween(Instant fromInclusive, Instant toExclusive);
}

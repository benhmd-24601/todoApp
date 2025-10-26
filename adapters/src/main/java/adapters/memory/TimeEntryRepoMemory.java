package adapters.memory;

import core.TaskId;
import core.TimeEntry;
import core.ports.TimeEntryRepo;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public final class TimeEntryRepoMemory implements TimeEntryRepo {
    private final List<TimeEntry> store = new ArrayList<>();

    @Override public synchronized void save(TimeEntry entry) { store.add(entry); }

    @Override public synchronized List<TimeEntry> findForTask(TaskId taskId) {
        return store.stream().filter(e -> e.taskId().equals(taskId)).toList();
    }

    @Override public synchronized List<TimeEntry> findBetween(Instant fromInclusive, Instant toExclusive) {
        return store.stream()
                .filter(e -> !e.start().isBefore(fromInclusive) && e.end().isBefore(toExclusive))
                .toList();
        // Note: adjust end bound logic as desired (exclusive vs inclusive)
    }
}

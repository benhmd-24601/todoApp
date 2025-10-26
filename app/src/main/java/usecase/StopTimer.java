package usecase;

import core.TimeEntry;
import core.TimerSession;
import core.ports.Clock;
import core.ports.TimeEntryRepo;
import core.ports.TimerSessionRepo;

public final class StopTimer {
    private final TimerSessionRepo timers;
    private final TimeEntryRepo entries;
    private final Clock clock;

    public StopTimer(TimerSessionRepo timers, TimeEntryRepo entries, Clock clock) {
        this.timers = timers; this.entries = entries; this.clock = clock;
    }

    public TimeEntry handle() {
        TimerSession session = timers.getActive()
                .orElseThrow(() -> new IllegalStateException("No active timer"));
        TimeEntry entry = session.stop(clock.now());
        entries.save(entry);
        timers.clearActive();
        return entry;
    }
}

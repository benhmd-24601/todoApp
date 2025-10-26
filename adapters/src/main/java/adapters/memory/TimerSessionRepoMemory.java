package adapters.memory;

import core.TimerSession;
import core.ports.TimerSessionRepo;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

public final class TimerSessionRepoMemory implements TimerSessionRepo {
    private final AtomicReference<TimerSession> active = new AtomicReference<>();

    @Override public Optional<TimerSession> getActive() {
        return Optional.ofNullable(active.get());
    }

    @Override public void saveActive(TimerSession session) {
        active.set(session);
    }

    @Override public void clearActive() {
        active.set(null);
    }
}

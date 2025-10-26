package core.ports;

import core.TimerSession;

import java.util.Optional;

public interface TimerSessionRepo {
    Optional<TimerSession> getActive();
    void saveActive(TimerSession session);
    void clearActive();
}

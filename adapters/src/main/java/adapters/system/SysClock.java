package adapters.system;

import core.ports.Clock;

import java.time.Instant;

public final class SysClock implements Clock {
    @Override public Instant now() { return Instant.now(); }
}

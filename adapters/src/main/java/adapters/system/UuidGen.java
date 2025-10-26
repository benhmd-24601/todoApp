package adapters.system;

import core.ports.IdGen;

import java.util.UUID;

public final class UuidGen implements IdGen {
    @Override public String newId() { return UUID.randomUUID().toString(); }
}

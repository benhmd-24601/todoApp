package adapters.memory;

import core.Task;
import core.TaskId;
import core.ports.TaskRepo;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class TaskRepoMemory implements TaskRepo {
    private final Map<TaskId, Task> store = new ConcurrentHashMap<>();

    @Override public void save(Task task) { store.put(task.id(), task); }

    @Override public Optional<Task> findById(TaskId id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override public List<Task> findAll() {
        return new ArrayList<>(store.values());
    }
}

package core.ports;

import core.Task;
import core.TaskId;

import java.util.List;
import java.util.Optional;

public interface TaskRepo {
    void save(Task task);
    Optional<Task> findById(TaskId id);
    List<Task> findAll();
}

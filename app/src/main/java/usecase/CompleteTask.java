package usecase;

import core.Task;
import core.TaskId;
import core.ports.Clock;
import core.ports.TaskRepo;

public final class CompleteTask {
    public record Command(String taskId) {}

    private final TaskRepo tasks;
    private final Clock clock;

    public CompleteTask(TaskRepo tasks, Clock clock) {
        this.tasks = tasks; this.clock = clock;
    }

    public void handle(Command cmd) {
        Task task = tasks.findById(new TaskId(cmd.taskId()))
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        task.complete(clock.now());
        tasks.save(task);
    }
}

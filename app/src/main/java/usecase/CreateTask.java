package usecase;

import core.Task;
import core.TaskId;
import core.ports.Clock;
import core.ports.IdGen;
import core.ports.TaskRepo;
import usecase.dto.TaskDto;

import java.time.Instant;
import java.util.Set;

public final class CreateTask {
    public record Command(String title, String notes, Integer plannedEstimateMinutes, Set<String> tags) {}

    private final TaskRepo tasks;
    private final IdGen ids;
    private final Clock clock;

    public CreateTask(TaskRepo tasks, IdGen ids, Clock clock) {
        this.tasks = tasks; this.ids = ids; this.clock = clock;
    }

    public TaskDto handle(Command cmd) {
        Instant now = clock.now();
        Task task = Task.create(new TaskId(ids.newId()), cmd.title(), cmd.notes(), now);
        if (cmd.plannedEstimateMinutes() != null) task.setPlannedEstimateMinutes(cmd.plannedEstimateMinutes());
        if (cmd.tags() != null) task.setTags(cmd.tags());
        tasks.save(task);
        return toDto(task);
    }

    private static TaskDto toDto(Task t) {
        return new TaskDto(
                t.id().value(), t.title(), t.notes(), t.status(),
                t.plannedEstimateMinutes(), t.tags(), t.createdAt(), t.dueAt(), t.completedAt()
        );
    }
}

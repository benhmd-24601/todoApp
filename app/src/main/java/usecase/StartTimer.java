package usecase;

import core.Task;
import core.TaskId;
import core.TimerSession;
import core.ports.Clock;
import core.ports.TaskRepo;
import core.ports.TimerSessionRepo;

public final class StartTimer {
    public record Command(String taskId) {}

    private final TaskRepo tasks;
    private final TimerSessionRepo timers;
    private final Clock clock;

    public StartTimer(TaskRepo tasks, TimerSessionRepo timers, Clock clock) {
        this.tasks = tasks; this.timers = timers; this.clock = clock;
    }

    public void handle(Command cmd) {
        if (timers.getActive().isPresent()) throw new IllegalStateException("Another timer is active");
        Task task = tasks.findById(new TaskId(cmd.taskId()))
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        task.markInProgress();
        tasks.save(task);
        timers.saveActive(TimerSession.start(task.id(), clock.now()));
    }
}

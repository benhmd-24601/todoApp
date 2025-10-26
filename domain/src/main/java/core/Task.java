package core;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

public final class Task {
    private final TaskId id;
    private String title;
    private String notes;
    private TaskStatus status;
    private Integer plannedEstimateMinutes; // nullable
    private final Set<String> tags = new HashSet<>();
    private final Instant createdAt;
    private Instant dueAt;
    private Instant completedAt;

    private Task(TaskId id, String title, String notes, Instant createdAt) {
        this.id = id;
        this.title = title;
        this.notes = notes;
        this.status = TaskStatus.TODO;
        this.createdAt = createdAt;
    }

    public static Task create(TaskId id, String title, String notes, Instant createdAt) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        return new Task(id, title.trim(), notes == null ? "" : notes.trim(), createdAt);
    }

    public void markInProgress() { this.status = TaskStatus.IN_PROGRESS; }
    public void complete(Instant when) { this.status = TaskStatus.DONE; this.completedAt = when; }
    public void archive() { this.status = TaskStatus.ARCHIVED; }

    public void setPlannedEstimateMinutes(Integer minutes) { this.plannedEstimateMinutes = minutes; }
    public void setDueAt(Instant dueAt) { this.dueAt = dueAt; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        this.title = title.trim();
    }
    public void setNotes(String notes) { this.notes = notes == null ? "" : notes.trim(); }
    public void setTags(Set<String> newTags) { tags.clear(); if (newTags != null) tags.addAll(newTags); }

    public TaskId id() { return id; }
    public String title() { return title; }
    public String notes() { return notes; }
    public TaskStatus status() { return status; }
    public Integer plannedEstimateMinutes() { return plannedEstimateMinutes; }
    public Set<String> tags() { return Set.copyOf(tags); }
    public Instant createdAt() { return createdAt; }
    public Instant dueAt() { return dueAt; }
    public Instant completedAt() { return completedAt; }
}

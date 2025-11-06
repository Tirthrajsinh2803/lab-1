package core.example.todo.Storage.core;

/** Represents a single to-do item with description and completion flag. */
public class Task {
    private final int id;
    private final String description;
    private boolean completed;

    public Task(int id, String description) {
        this.id = id;
        this.description = description == null ? "" : description.trim();
        this.completed = false;
    }

    /** Returns the task id. */
    public int getId() { return id; }

    /** Returns the description. */
    public String getDescription() { return description; }

    /** Returns true if task is complete. */
    public boolean isCompleted() { return completed; }

    /** Marks task completed. */
    public void complete() { this.completed = true; }
}

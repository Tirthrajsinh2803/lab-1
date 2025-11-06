package core.example.todo.Storage.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** In-memory list of tasks with add/complete/remove-completed operations. */
public class TodoList {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    /** Adds a new task and returns it. */
    public Task add(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
        Task t = new Task(nextId++, description);
        tasks.add(t);
        return t;
    }

    /** Marks the task (by 1-based display index) as completed. */
    public void completeByIndex(int displayIndex) {
        Task t = getByDisplayIndex(displayIndex);
        t.complete();
    }

    /** Removes all completed tasks and returns count removed. */
    public int removeCompleted() {
        int before = tasks.size();
        tasks.removeIf(Task::isCompleted);
        return before - tasks.size();
    }

    /** Returns an unmodifiable view of tasks. */
    public List<Task> all() { return Collections.unmodifiableList(tasks); }

    /** Utility to resolve UI 1-based index to list entry. */
    private Task getByDisplayIndex(int displayIndex) {
        if (displayIndex < 1 || displayIndex > tasks.size()) {
            throw new IndexOutOfBoundsException("Invalid task number.");
        }
        return tasks.get(displayIndex - 1);
    }
}

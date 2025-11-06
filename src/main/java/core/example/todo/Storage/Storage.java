package core.example.todo.Storage;

import core.example.todo.Storage.core.Task;
import java.io.IOException;
import java.util.List;

/** Abstraction for saving/loading tasks so we can test independently. */
public interface Storage {
    /** Loads tasks and returns them; may be empty if file missing. */
    List<Task> load() throws IOException;

    /** Persists tasks atomically (overwrite). */
    void save(List<Task> tasks) throws IOException;
}

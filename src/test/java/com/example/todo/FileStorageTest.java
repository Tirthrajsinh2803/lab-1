package com.example.todo;

import core.example.todo.Storage.core.TodoList;
import core.example.todo.Storage.FileStorage;
import org.junit.jupiter.api.Test;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;


public class FileStorageTest {
    @Test
    void save_then_load_roundTrips() throws Exception {
        Path tmpDir = Files.createTempDirectory("todo");
        Path file = tmpDir.resolve("tasks.txt");
        var storage = new FileStorage(file);

        var list = new TodoList();
        list.add("One");
        list.add("Two");
        list.completeByIndex(2);
        storage.save(list.all());

        var loaded = storage.load();
        assertEquals(2, loaded.size());
        assertFalse(loaded.get(0).isCompleted());
        assertTrue(loaded.get(1).isCompleted());
    }
}

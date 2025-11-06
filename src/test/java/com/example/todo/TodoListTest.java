package com.example.todo;

import core.example.todo.Storage.core.TodoList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TodoListTest {

    @Test
    void add_createsTask() {
        var list = new TodoList();
        var t = list.add("Review JUnit");
        assertEquals("Review JUnit", t.getDescription());
        assertFalse(t.isCompleted());
        assertEquals(1, list.all().size());
    }

    @Test
    void completeByIndex_marksTaskDone() {
        var list = new TodoList();
        list.add("A");
        list.completeByIndex(1);
        assertTrue(list.all().get(0).isCompleted());
    }

    @Test
    void removeCompleted_removesOnlyCompleted() {
        var list = new TodoList();
        list.add("A");
        list.add("B");
        list.completeByIndex(2);
        int removed = list.removeCompleted();
        assertEquals(1, removed);
        assertEquals(1, list.all().size());
        assertEquals("A", list.all().get(0).getDescription());
    }

    @Test
    void add_rejectsBlankDescription() {
        var list = new TodoList();
        assertThrows(IllegalArgumentException.class, () -> list.add("   "));
    }
}

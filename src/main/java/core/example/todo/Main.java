package core.example.todo;

import core.example.todo.Storage.app.ConsoleUI;
import core.example.todo.Storage.core.TodoList;
import core.example.todo.Storage.FileStorage;
import java.nio.file.Path;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws Exception {
        var todo = new TodoList();
        var storage = new FileStorage(Path.of("data", "tasks.txt"));
        var ui = new ConsoleUI(todo, storage, new Scanner(System.in));
        ui.run();
    }
}

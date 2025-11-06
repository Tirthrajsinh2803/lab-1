package core.example.todo.Storage;

import core.example.todo.Storage.core.Task;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** File-based storage using a simple CSV: id,completed(0/1),description. */
public class FileStorage implements Storage {
    private final Path path;

    public FileStorage(Path path) {
        this.path = path;
    }

    @Override
    public List<Task> load() throws IOException {
        if (!Files.exists(path)) return new ArrayList<>();
        List<Task> list = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                // CSV: id,completed,description
                String[] parts = line.split(",", 3);
                int id = Integer.parseInt(parts[0]);
                boolean completed = "1".equals(parts[1]);
                String desc = parts.length > 2 ? parts[2] : "";
                Task t = new Task(id, desc);
                if (completed) t.complete();
                list.add(t);
            }
        }
        return list;
    }

    @Override
    public void save(List<Task> tasks) throws IOException {
        Files.createDirectories(path.getParent());
        Path tmp = path.resolveSibling(path.getFileName() + ".tmp");
        try (BufferedWriter bw = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
            for (Task t : tasks) {
                bw.write(t.getId() + "," + (t.isCompleted() ? "1" : "0") + "," + t.getDescription());
                bw.newLine();
            }
        }
        Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }
}

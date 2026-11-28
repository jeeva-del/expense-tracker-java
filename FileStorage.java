import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileStorage {
    private final Path file;

    public FileStorage(String fileName) { this.file = Paths.get(fileName); }

    public List<Expense> load() {
        List<Expense> list = new ArrayList<>();
        if (!Files.exists(file)) return list;
        try {
            for (String line : Files.readAllLines(file)) {
                if (!line.isBlank()) list.add(Expense.fromCsv(line));
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not read data file: " + e.getMessage());
        }
        return list;
    }

    public void save(List<Expense> expenses) {
        List<String> lines = new ArrayList<>();
        for (Expense e : expenses) lines.add(e.toCsv());
        try {
            Files.write(file, lines);
        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
    }
}

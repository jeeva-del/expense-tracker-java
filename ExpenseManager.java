import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseManager {
    private final List<Expense> expenses;
    private final FileStorage storage;
    private int nextId;

    public ExpenseManager(FileStorage storage) {
        this.storage = storage;
        this.expenses = storage.load();
        this.nextId = expenses.stream().mapToInt(Expense::getId).max().orElse(0) + 1;
    }

    public void add(String title, double amount, Category category, LocalDate date) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        expenses.add(new Expense(nextId++, title, amount, category, date));
        storage.save(expenses);
    }

    public boolean delete(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);
        if (removed) storage.save(expenses);
        return removed;
    }

    public List<Expense> all() {
        return expenses.stream()
                .sorted(Comparator.comparing(Expense::getDate).reversed())
                .collect(Collectors.toList());
    }

    public List<Expense> search(String keyword) {
        String k = keyword.toLowerCase();
        return expenses.stream()
                .filter(e -> e.getTitle().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public double total() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    public Map<Category, Double> totalByCategory() {
        return expenses.stream().collect(Collectors.groupingBy(
                Expense::getCategory, TreeMap::new, Collectors.summingDouble(Expense::getAmount)));
    }

    public double monthTotal(int year, int month) {
        return expenses.stream()
                .filter(e -> e.getDate().getYear() == year && e.getDate().getMonthValue() == month)
                .mapToDouble(Expense::getAmount).sum();
    }
}

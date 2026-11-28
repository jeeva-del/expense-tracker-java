import java.time.LocalDate;
import java.util.*;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager(new FileStorage("expenses.csv"));
        System.out.println("=== Expense Tracker ===");
        boolean running = true;
        while (running) {
            printMenu();
            switch (readLine("Choose: ")) {
                case "1": addExpense(manager); break;
                case "2": show(manager.all()); break;
                case "3": show(manager.search(readLine("Keyword: "))); break;
                case "4": deleteExpense(manager); break;
                case "5": summary(manager); break;
                case "0": running = false; break;
                default: System.out.println("Invalid option.");
            }
        }
        System.out.println("Bye!");
    }

    private static void printMenu() {
        System.out.println("\n1. Add expense\n2. View all\n3. Search\n4. Delete\n5. Summary\n0. Exit");
    }

    private static void addExpense(ExpenseManager m) {
        try {
            String title = readLine("Title: ");
            double amount = Double.parseDouble(readLine("Amount: "));
            System.out.println("Categories: " + Arrays.toString(Category.values()));
            Category cat = Category.from(readLine("Category: "));
            String d = readLine("Date (yyyy-mm-dd, blank = today): ");
            LocalDate date = d.isBlank() ? LocalDate.now() : LocalDate.parse(d);
            m.add(title, amount, cat, date);
            System.out.println("Added.");
        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    private static void deleteExpense(ExpenseManager m) {
        try {
            int id = Integer.parseInt(readLine("Expense id: "));
            System.out.println(m.delete(id) ? "Deleted." : "No expense with that id.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number.");
        }
    }

    private static void show(List<Expense> list) {
        if (list.isEmpty()) { System.out.println("Nothing to show."); return; }
        list.forEach(System.out::println);
    }

    private static void summary(ExpenseManager m) {
        LocalDate now = LocalDate.now();
        System.out.printf("Total spent: Rs.%.2f%n", m.total());
        System.out.printf("This month : Rs.%.2f%n", m.monthTotal(now.getYear(), now.getMonthValue()));
        System.out.println("By category:");
        m.totalByCategory().forEach((c, amt) -> System.out.printf("  %-10s Rs.%.2f%n", c, amt));
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine();
    }
}

import java.time.LocalDate;

public class Expense {
    private final int id;
    private final String title;
    private final double amount;
    private final Category category;
    private final LocalDate date;

    public Expense(int id, String title, double amount, Category category, LocalDate date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public Category getCategory() { return category; }
    public LocalDate getDate() { return date; }

    public String toCsv() {
        return id + "," + title.replace(",", " ") + "," + amount + "," + category + "," + date;
    }

    public static Expense fromCsv(String line) {
        String[] p = line.split(",");
        return new Expense(Integer.parseInt(p[0]), p[1], Double.parseDouble(p[2]),
                Category.from(p[3]), LocalDate.parse(p[4]));
    }

    @Override
    public String toString() {
        return String.format("#%-3d %-18s Rs.%-9.2f %-10s %s", id, title, amount, category, date);
    }
}

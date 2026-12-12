import java.time.LocalDate;

public class Expense {
    private int id;
    private String title;
    private double amount;
    private String category;
    private LocalDate date;

   public Expense(int id, String title, String category, double amount, LocalDate date) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                ", date=" + date +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setAmount(double amount) {
    if (amount >= 0) {
        this.amount = amount;
    } else {
        System.out.println("Amount cannot be negative.");
    }
}


public void setTitle(String title) {
    this.title = title;
}

public void setCategory(String category) {
    this.category = category;
}}
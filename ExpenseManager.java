import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.time.YearMonth;
import java.util.TreeMap;

public class ExpenseManager {
    private ArrayList<Expense> expenses;
    private int nextId;

    public ExpenseManager() {
        expenses = FileManager.loadExpenses();
        nextId = 1;

        for (Expense expense : expenses) {
            if (expense.getId() >= nextId) {
                nextId = expense.getId() + 1;
            }
        }
    }

    public void addExpense(String title, String category, double amount, LocalDate date) {

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        if (title.trim().isEmpty()) {
            System.out.println("Expense title cannot be empty.");
            return;
        }

        if (category.trim().isEmpty()) {
            System.out.println("Expense category cannot be empty.");
            return;
        }

        Expense expense = new Expense(
                nextId,
                title,
                category,
                amount,
                date);

        expenses.add(expense);

        FileManager.saveExpenses(expenses);

        nextId++;
    }

    public void viewExpenses() {
        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }

    public double calculateTotal() {

        double total = 0;

        for (Expense expense : expenses) {
            total = total + expense.getAmount();
        }
        return total;
    }

    public Expense findExpenseById(int id) {

        for (Expense expense : expenses) {

            if (expense.getId() == id) {
                return expense;
            }
        }

        return null;
    }

    public boolean deleteExpense(int id) {

        Expense expense = findExpenseById(id);

        if (expense != null) {
            expenses.remove(expense);

            FileManager.saveExpenses(expenses);

            return true;
        }

        return false;
    }

    public boolean updateExpense(int id, String title, String category, double amount) {

        Expense expense = findExpenseById(id);

        if (expense == null) {
            return false;
        }

        if (amount <= 0 || title.trim().isEmpty() || category.trim().isEmpty()) {
            System.out.println("Invalid details. Update cancelled.");
            return false;
        }

        expense.setTitle(title);
        expense.setCategory(category);
        expense.setAmount(amount);

        FileManager.saveExpenses(expenses);

        return true;
    }

    public void categorySummary() {

        HashMap<String, Double> summary = new HashMap<>();

        for (Expense expense : expenses) {

            String category = expense.getCategory();
            double amount = expense.getAmount();

            summary.put(
                    category,
                    summary.getOrDefault(category, 0.0) + amount);
        }

        System.out.println("\n===== CATEGORY-WISE EXPENSE SUMMARY =====");

        if (summary.isEmpty()) {
            System.out.println("No expenses available.");
            return;
        }

        for (String category : summary.keySet()) {

            System.out.println(
                    category + " : Rs. " + summary.get(category));
        }
    }

    public void monthlySummary() {

        TreeMap<YearMonth, Double> summary = new TreeMap<>();

        for (Expense expense : expenses) {

            YearMonth month = YearMonth.from(expense.getDate());

            summary.put(
                    month,
                    summary.getOrDefault(month, 0.0) + expense.getAmount());
        }

        System.out.println("\n===== MONTHLY EXPENSE SUMMARY =====");

        if (summary.isEmpty()) {
            System.out.println("No expenses available.");
            return;
        }

        for (YearMonth month : summary.keySet()) {
            System.out.println(
                    month + " : Rs. " + summary.get(month));
        }
    }

public void searchByCategory(String category) {

    boolean found = false;

    System.out.println("\n===== SEARCH RESULTS =====");

    for (Expense expense : expenses) {

        if (expense.getCategory().equalsIgnoreCase(category)) {

            System.out.println(expense);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No expenses found in this category.");
    }
}


}
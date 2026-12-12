import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Create ExpenseManager object
        ExpenseManager manager = new ExpenseManager();

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("================================");
            System.out.println("       EXPENSE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Calculate Total");
            System.out.println("5. Delete Expense");
            System.out.println("6. Update Expense");
            System.out.println("7. Category-wise Summary");
            System.out.println("8. Monthly Expense Summary");
            System.out.println("9. Search by Category");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter expense title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount! Please enter a number.");
                        sc.nextLine();
                        break;
                    }

                    double amount = sc.nextDouble();
                    sc.nextLine();

                    if (amount <= 0) {
                        System.out.println("Amount must be greater than zero.");
                        break;
                    }

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    LocalDate date;
                    try {
                        System.out.print("Enter expense date (YYYY-MM-DD): ");
                        String dateInput = sc.nextLine();

                        date = LocalDate.parse(dateInput);

                    } catch (java.time.format.DateTimeParseException e) {
                        System.out.println("Invalid date format! Please use YYYY-MM-DD.");
                        break;
                    }
                    if (date.isAfter(LocalDate.now())) {
                        System.out.println("Expense date cannot be in the future.");
                        break;
                    }
                    // Create expense using the values entered by user
                    /*
                     * Expense expense = new Expense(
                     * 1,
                     * title,
                     * category,
                     * amount,
                     * LocalDate.now()
                     * );
                     */

                    manager.addExpense(title, category, amount, date);

                    System.out.println("Expense added successfully!");

                    break;

                case 2:

                    System.out.println("\nYour Expenses:");
                    manager.viewExpenses();

                    break;
                case 3:

                    System.out.print("Enter expense ID to search: ");
                    int searchId = sc.nextInt();

                    Expense foundExpense = manager.findExpenseById(searchId);

                    if (foundExpense != null) {
                        System.out.println("Expense found:");
                        System.out.println(foundExpense);
                    } else {
                        System.out.println("Expense not found.");
                    }

                    break;
                case 4:

                    double total = manager.calculateTotal();

                    System.out.println("Total Expenses: Rs. " + total);

                    break;
                case 5:

                    System.out.print("Enter expense ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = manager.deleteExpense(deleteId);

                    if (deleted) {
                        System.out.println("Expense deleted successfully!");
                    } else {
                        System.out.println("Expense not found.");
                    }

                    break;

                case 6:

                    System.out.print("Enter expense ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter new amount: ");
                    double newAmount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter new category: ");
                    String newCategory = sc.nextLine();

                    boolean updated = manager.updateExpense(
                            updateId,
                            newTitle,
                            newCategory,
                            newAmount);

                    if (updated) {
                        System.out.println("Expense updated successfully!");
                    } else {
                        System.out.println("Expense not found.");
                    }

                    break;
                case 7:
                    manager.categorySummary();
                    break;
                case 8:
                    manager.monthlySummary();
                    break;
                case 9:
                    System.out.print("Enter category to search: ");
                    String searchCategory = sc.nextLine();

                    manager.searchByCategory(searchCategory);
                    break;
                case 10:
                    running = false;
                    System.out.println("Thank you for using Expense Tracker!");

                    break;

                default:

                    System.out.println("Invalid choice. Please enter 1-10.");

            }
        }

        sc.close();
    }
}

/*
 * int choice = sc.nextInt();
 * if (choice == 1) {
 * 
 * sc.nextLine();
 * 
 * System.out.print("Enter expense title: ");
 * String title = sc.nextLine();
 * 
 * System.out.print("Enter amount: ");
 * double amount = sc.nextDouble();
 * 
 * sc.nextLine();
 * 
 * System.out.print("Enter category: ");
 * String category = sc.nextLine();
 * 
 * Expense exp1 = new Expense(
 * 1,
 * "Lunch",
 * "food",
 * 789.00,
 * LocalDate.now()
 * );
 * 
 * manager.addExpense(exp1);
 * 
 * System.out.println("Expense added successfully!");
 * }
 * 
 * if (choice == 6) {
 * running = false;
 * }
 * }
 */
/*
 * Expense obj = new Expense(
 * 1,
 * "shoes",
 * "H&M",
 * 2340.99,
 * LocalDate.now());
 */

/*
 * System.out.println(obj);
 * System.out.println(obj.getTitle());
 * System.out.println("Original amount: " + obj.getAmount());
 * obj.setAmount(250.00);
 * System.out.println(obj.getAmount());
 */
/*
 * ExpenseManager manager = new ExpenseManager();
 * manager.addExpense(obj);
 * 
 * manager.viewExpenses();
 * System.out.println("The Total Expenses in Rs.:"+ manager.calculateTotal());
 * Expense foundExpense=manager.findExpenseById(1);
 * System.out.println("Found Expense. "+ foundExpense);
 * boolean deleted=manager.deleteExpense(1);
 * System.out.println("Deleted: " + deleted);
 * manager.viewExpenses();
 */

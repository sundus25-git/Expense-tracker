import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.time.LocalDate;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileManager {

    public static void saveExpenses(ArrayList<Expense> expenses) {

        try {
            PrintWriter writer = new PrintWriter(
                new FileWriter("expenses.txt")
            );

            for (Expense expense : expenses) {
                writer.println(
                    expense.getId() + "," +
                    expense.getTitle() + "," +
                    expense.getCategory() + "," +
                    expense.getAmount() + "," +
                    expense.getDate()
                );
            }

            writer.close();

            System.out.println("Expenses saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }


public static ArrayList<Expense> loadExpenses() {

    ArrayList<Expense> expenses = new ArrayList<>();

    try {
        BufferedReader reader = new BufferedReader(
            new FileReader("expenses.txt")
        );

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            int id = Integer.parseInt(data[0]);
            String title = data[1];
            String category = data[2];
            double amount = Double.parseDouble(data[3]);
            LocalDate date = LocalDate.parse(data[4]);

            Expense expense = new Expense(
                id, title, category, amount, date
            );

            expenses.add(expense);
        }

        reader.close();

     } catch (java.io.FileNotFoundException e) {
    System.out.println("Starting with an empty expense list.");
} catch (IOException e) {
    System.out.println("Error loading expenses: " + e.getMessage());
}

    return expenses;
}

}

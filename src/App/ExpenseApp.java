package App;
import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ExpenseApp {
  Scanner sc = new Scanner(System.in);
  private ArrayList<Expense> expenses = new ArrayList<>();
  private HashMap<String, Double> categoryTotal = new HashMap<>();
  private static final String FILE_NAME = "Expenses.txt";

  private double totalbudget = 0;
  private double totalcost = 0;

  //Add Expense
  public void addExpense() {
    System.out.println("Enter the Expense Details: ");

    System.out.print("Enter the Title: ");
    String title = sc.nextLine();

    System.out.print("Enter the Category: ");
    String category = sc.nextLine();

    System.out.print("Enter the Cost: ");
    double cost = Double.parseDouble(sc.nextLine());
    totalcost += cost;

    System.out.println();
    LocalDate date = LocalDate.now();

    expenses.add(new Expense(title, category, cost, date));
  }

  public void getTotal() {
    System.out.println("Total Cost: " + totalcost);
  }

  public void ViewExpense() {
    if(expenses.isEmpty()) {System.out.println("\nThe list is empty.");}
    else {
      for(Expense e : expenses) {
        System.out.println(e);
      }
    }
  }

  //Category Summary
  public void showCatergorySummary() {
    for (Expense e : expenses) {
        categoryTotal.put(
            e.getCategory(),
            categoryTotal.getOrDefault(e.getCategory(), 0.0) + e.getCost()
        );
    }
    System.out.println("\nCategory Total:");
    for (String c : categoryTotal.keySet()) {
        System.out.println(c + ": " + categoryTotal.get(c));
    }
    System.out.println();
  }

  //Saving data to file
  public void saveToFile() {
    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for(Expense e : expenses) {
          writer.write(e.toFileString());
          writer.newLine();
        }

        writer.close();
        System.out.println("Data Saved Successfully");

    } catch (IOException e) {
      System.out.println("Error saving file");
    }
  }

  //Loading from the file
  public void loadFromFile() {
    try {
      BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
      String line;

      while((line = reader.readLine()) != null) {
        String[] text = line.split(",");

        if(text.length != 4) {
          System.out.println("Skipping Invalid Line: " + line);
          continue;
        }

        try{
          String title = text[0];
          String category = text[1];
          Double cost = Double.parseDouble(text[2]);
          LocalDate date = LocalDate.parse(text[3]);

          //Updates
          totalcost += cost;

          expenses.add(new Expense(title, category, cost, date));
        } 
        catch(NumberFormatException e) {
          System.out.println("Invalid Number Format in line: " + line);
        }
      }
      System.out.println("Successfully loaded the data");
      reader.close();
    } 
    catch (IOException e) {
      System.out.println("Error occured while loading");
    }
  }

  //Clear Save Date File
  public void clearAllData() {
    expenses.clear();

    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        writer.write("");
        writer.close();

        System.out.println("All Data cleared Successfully..");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  //Search Expense
  public void searchExpense(String keyword) {
    keyword = keyword.toLowerCase();
    boolean found = false;
    int count = 0;

    for(Expense e : expenses) {
      if(e.getTitle().toLowerCase().contains(keyword) || e.getCategory().toLowerCase().contains(keyword)) {
        System.out.println(e);
        found = true;
        count++;
      }
    }
    System.out.println("Searches found: " + count);

    if(!found) {
      System.out.println("No match found");
    }
  }

  //Monthly Summary
  public void monthlySummary(int month) {
    double total = 0.0d;

    for(Expense e : expenses) {
      if(e.getDate().getMonthValue() == month) {
        total += e.getCost();
      }
    }

    System.out.println("Total for Month " + month + " : " + total);
  }

  //Set Budget
  public void setBudget() {
    System.out.print("Enter the budget for this month: ");
    totalbudget = sc.nextDouble();
    System.out.println("Budget set successfully");
  }

  //Check Bugdet
  public void checkBudget() {
    if (totalbudget == 0) {
        System.out.println("⚠️ Budget not set!");
        return;
    }

    double percentage = (totalcost / totalbudget) * 100;

    System.out.println("Total spent: " + totalcost);
    System.out.println("Budget: " + totalbudget);

    if (percentage >= 100) {
        System.out.println("❌ You have exceeded your budget!");
    } 
    else if (percentage >= 80) {
        System.out.println("⚠️ Warning: You have used " + percentage + "% of your budget");
    } 
    else {
        System.out.println("✅ You are within budget");
    }
}
}

package App;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      ExpenseApp app = new ExpenseApp();
      app.loadFromFile();

      System.out.println("Expense Tracker App");
      
      while (true) { 
          System.out.println("1. Add Expense");
          System.out.println("2. View Expense");
          System.out.println("3. Total Spending");
          System.out.println("4. View Category Total");
          System.out.println("5. Clear Data");
          System.out.println("6. Search Expense");
          System.out.println("7. Monthly Expense");
          System.out.println("8. Set Monthly Budget");
          System.out.println("9. Check Budget");
          System.out.println("10. Exit");

          System.out.print("Enter the choice: ");
          int choice = sc.nextInt();

          switch(choice) {
            case 1: app.addExpense();
                    break;

            case 2: app.ViewExpense();
                    break;

            case 3: app.getTotal();
                    break;

            case 4: app.showCatergorySummary();
                    break;

            case 5: app.clearAllData();
                    break;

            case 6: System.out.print("Enter the title of catefory to check: ");
                    String keyword = sc.next();
                    app.searchExpense(keyword);
                    break;

            case 7: System.out.print("Enter the month (1-12): ");
                    int month = sc.nextInt();
                    app.monthlySummary(month);
                    break;

            case 8: app.setBudget();
                    break;

            case 9: app.checkBudget();
                    break;
                    
            case 10: app.saveToFile();
                    System.out.println("Data Saved to file..\nExiting..");
                    System.exit(0);
                }
        }
  }
}

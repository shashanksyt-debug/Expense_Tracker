package App;
import java.time.LocalDate;

public class Expense {
  final private String title;
  final private String category;
  final private double cost;
  final private LocalDate date;

  public Expense(String title, String category, double cost, LocalDate date) {
    this.title = title;
    this.category = category;
    this.cost = cost;
    this.date = date;
  }

  double getCost() { return cost; }
  String getCategory() { return category; }
  String getTitle() { return title; }
  LocalDate getDate() { return date; }

  @Override
  public String toString() {
    return title + " | " + cost + " | " + category + " | " + date + "\n";
  }

  //Upgrades
  public String toFileString() {
    return title + "," + category + "," + cost + "," + date;
  }
}

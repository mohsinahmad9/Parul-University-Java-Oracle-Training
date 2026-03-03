/*
Create a class ItemType with the following attributes.
Mark all of them as private and included appropriate getters/setters, also include constructors. And override the toString method to print details of the ItemType object.

Create a class ArrayListObjectMain and in the main method get the details of ItemTypes and store them in an ArrayList.

All class names, attribute names, and method names should be the same as specified in the problem statement.

 Note: Use "%-20s%-20s%-20s" for formatting output in tabular format, display double values with 1 decimal place.
 */
 public class ItemType {
    private String name;
    private Double deposit;
    private Double costPerDay;

    // Default constructor
    public ItemType() {
    }

    // Parameterized constructor
    public ItemType(String name, Double deposit, Double costPerDay) {
        this.name = name;
        this.deposit = deposit;
        this.costPerDay = costPerDay;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public Double getDeposit() {
        return deposit;
    }

    public Double getCostPerDay() {
        return costPerDay;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDeposit(Double deposit) {
        this.deposit = deposit;
    }

    public void setCostPerDay(Double costPerDay) {
        this.costPerDay = costPerDay;
    }

    // toString method
    @Override
    public String toString() {
        return String.format("%-20s%-20.1f%-20.1f", name, deposit, costPerDay);
    }
}
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListObjectMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<ItemType> list = new ArrayList<>();

        // Read number of item types
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            double deposit = sc.nextDouble();
            double costPerDay = sc.nextDouble();
            sc.nextLine(); // consume newline

            ItemType item = new ItemType(name, deposit, costPerDay);
            list.add(item);
        }

        // Print header
        System.out.printf("%-20s%-20s%-20s\n", "Name", "Deposit", "CostPerDay");

        // Print each ItemType
        for (ItemType item : list) {
            System.out.println(item);
        }

        sc.close();
    }
}
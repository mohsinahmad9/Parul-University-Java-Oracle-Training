/*Use remove() and isEmpty() methods of the ArrayList API and implement them in our application. let's experiment with Hall class for performing these methods.
Create a class named Hall having the following private attributes.
Include getters and Setters for the attributes
Include default and parameterized constructors.
Format for a parameterized constructor is
Hall(String name, String contactNumber, Double costPerDay,String ownerName)
The Hall class contains the following method.
Create a driver class called Main. In the Main method, obtain input from the console If the list is empty and a remove action is performed display "The list is empty" and terminate. Display the Hall details by iterating the Hall List and calling the display() method after removing action.

Hint: Use isEmpty() and remove() methods of ArrayList api.

Use System.out.printf("%-20s%-20s%-20s%-20s") for displaying the Hall details in tabular form.

Note: Strictly adhere to the Object-Oriented specifications given in the problem statement.

All class names, attribute names, and method names should be the same as specified in the problem statement.
*/
public class Hall {

    private String name;
    private String contactNumber;
    private Double costPerDay;
    private String ownerName;

    // Default constructor
    public Hall() {
    }

    // Parameterized constructor
    public Hall(String name, String contactNumber, Double costPerDay, String ownerName) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.costPerDay = costPerDay;
        this.ownerName = ownerName;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public Double getCostPerDay() {
        return costPerDay;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setCostPerDay(Double costPerDay) {
        this.costPerDay = costPerDay;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    // Display method
    public void display() {
        System.out.printf("%-20s%-20s%-20.1f%-20s\n",
                name, contactNumber, costPerDay, ownerName);
    }
}

import java.util.ArrayList;
import java.util.Scanner;

public class MainHallExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Hall> hallList = new ArrayList<>();

        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Read hall details
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            String contact = sc.nextLine();
            Double cost = sc.nextDouble();
            sc.nextLine(); // consume newline
            String owner = sc.nextLine();

            Hall hall = new Hall(name, contact, cost, owner);
            hallList.add(hall);
        }

        // Perform remove operation
        if (hallList.isEmpty()) {
            System.out.println("The list is empty");
            return;
        }

        // Remove first element (example removal)
        hallList.remove(0);

        // After removal check again
        if (hallList.isEmpty()) {
            System.out.println("The list is empty");
            return;
        }

        // Display remaining halls
        System.out.printf("%-20s%-20s%-20s%-20s\n",
                "Name", "Contact Number", "CostPerDay", "Owner Name");

        for (Hall h : hallList) {
            h.display();
        }

        sc.close();
    }
}
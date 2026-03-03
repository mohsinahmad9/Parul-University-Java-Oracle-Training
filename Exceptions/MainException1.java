
/*
NumberFormatException
Another common type of exception that you would have come across already. When you use BufferedReader to read input you need to parse String it into various datatypes like Integer, and Double. For example, If you try to parse a String ("abc") into Integer, it throws NumberFormatException. So let's try to handle this NumberFormat exception.
In our application, while acquiring attributes for classes like ItemType, this exception may occur. So try to handle it in this program.
Create a class ItemType with the following attribute,
Add appropriate getter/setter, default, and parameterized constructor. public ItemType(String name, Double deposit, Double costPerDay). Override toString() and print the details.
Handle the NumberFormatException in the Main Class.
Refer to sample input/output for other further details and the format of the output.
/*
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class ItemType {
    private String name;
    private Double deposit;
    private Double costPerDay;

    public ItemType() {
    }
    public ItemType(String name, Double deposit, Double costPerDay) {
        this.name = name;
        this.deposit = deposit;
        this.costPerDay = costPerDay;
    }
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
    @Override
    public String toString() {
        return name + " " + deposit + " " + costPerDay;
    }
}

public class MainException1 {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            String name = br.readLine();
            String depositStr = br.readLine();
            String costStr = br.readLine();

            Double deposit = Double.parseDouble(depositStr);
            Double costPerDay = Double.parseDouble(costStr);

            ItemType item = new ItemType(name, deposit, costPerDay);
            System.out.println(item.toString());

        } catch (NumberFormatException e) {
            System.out.println(e.toString());
        } catch (IOException e) {
            System.out.println(e.toString());
        }
    }
}
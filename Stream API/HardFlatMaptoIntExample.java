import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    int price;
    int qty;

    Product(String name, int price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
}

class Order {
    List<Product> products;

    Order(List<Product> products) {
        this.products = products;
    }
}

public class HardFlatMaptoIntExample {
    public static void main(String[] args) {

        Order order1 = new Order(List.of(
                new Product("Laptop", 60000, 1),
                new Product("Mouse", 800, 2)
        ));

        Order order2 = new Order(List.of(
                new Product("Keyboard", 1500, 1),
                new Product("USB", 300, 3)
        ));

        List<Order> orders = List.of(order1, order2);

        int grandTotal = orders.stream()
                .flatMapToInt(order ->
                        order.products.stream()
                              .mapToInt(p -> p.price * p.qty)
                )
                .sum();

        System.out.println("Grand Total: " + grandTotal);
    }
}
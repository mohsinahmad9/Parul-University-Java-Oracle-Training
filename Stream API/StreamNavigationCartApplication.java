import java.util.*;
import java.util.stream.*;

class Product {
    int id;
    String name;
    int price;
    int qty;

    Product(int id, String name, int price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | Price: " + price + " | Qty: " + qty;
    }
}

public class StreamNavigationCartApplication {

    static List<Product> productList = new ArrayList<>();
    static List<Product> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int productIdCounter = 1;

    public static void main(String[] args) {

        // Initial products
        productList.add(new Product(productIdCounter++, "Laptop", 60000, 1));
        productList.add(new Product(productIdCounter++, "Mouse", 800, 1));
        productList.add(new Product(productIdCounter++, "Keyboard", 1500, 1));

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. View Products");
            System.out.println("2. Add New Product");
            System.out.println("3. Add To Cart");
            System.out.println("4. Increase Quantity in Cart");
            System.out.println("5. View Cart & Total");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1 -> viewProducts();
                case 2 -> addNewProduct();
                case 3 -> addToCart();
                case 4 -> increaseQuantity();
                case 5 -> viewCart();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid Choice");

            }

        } while (choice != 0);
    }

    static void viewProducts() {
        System.out.println("\nAvailable Products:");
        productList.forEach(System.out::println);
    }

    static void addNewProduct() {
        System.out.print("Enter product name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        int price = sc.nextInt();

        productList.add(new Product(productIdCounter++, name, price, 1));
        System.out.println("Product Added Successfully!");
    }

    static void addToCart() {
        System.out.print("Enter Product ID to add to cart: ");
        int id = sc.nextInt();

        productList.stream()
                .filter(p -> p.id == id)
                .findFirst()
                .ifPresentOrElse(
                        p -> {
                            cart.add(new Product(p.id, p.name, p.price, 1));
                            System.out.println("Added to Cart!");
                        },
                        () -> System.out.println("Product Not Found")
                );
    }

    static void increaseQuantity() {
        System.out.print("Enter Product ID in cart: ");
        int id = sc.nextInt();

        cart.stream()
                .filter(p -> p.id == id)
                .findFirst()
                .ifPresentOrElse(
                        p -> {
                            p.qty++;
                            System.out.println("Quantity Increased!");
                        },
                        () -> System.out.println("Product Not in Cart")
                );
    }

    static void viewCart() {

        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\nCart Items:");
        cart.forEach(System.out::println);

        // Stream API used here
        int total = cart.stream()
                .mapToInt(p -> p.price * p.qty)
                .sum();

        System.out.println("Total Amount: " + total);
    }
}
import java.util.*;
import java.util.stream.*;

class Product {
    private int id;
    private String title;
    private double price;
    private int qty;

    public Product(int id, String title, double price, int qty) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.qty = qty;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public int getQty() { return qty; }

    @Override
    public String toString() {
        return title + " | Price: " + price + " | Qty: " + qty;
    }
}

class AddToCart {
    private List<Product> cartItems = new ArrayList<>();

    public void addProduct(Product p) {
        cartItems.add(p);
    }

    public List<Product> getCartItems() {
        return cartItems;
    }
}

public class StreamCartExample {

    public static void main(String[] args) {

        // 5 products create kiye
        Product p1 = new Product(1, "Laptop", 60000, 1);
        Product p2 = new Product(2, "Mouse", 800, 2);
        Product p3 = new Product(3, "Keyboard", 1500, 1);
        Product p4 = new Product(4, "Monitor", 12000, 1);
        Product p5 = new Product(5, "USB Cable", 300, 3);

        // AddToCart object
        AddToCart addToCart = new AddToCart();

        // 3 products cart me add kiye
        addToCart.addProduct(p1);
        addToCart.addProduct(p2);
        addToCart.addProduct(p5);

        List<Product> cart = addToCart.getCartItems();

        // ----------------------------
        // 
        // ----------------------------
        System.out.println("Products with price > 500:");

        cart.stream()
            .filter(product -> product.getPrice() > 500)
            .forEach(System.out::println);

        // ----------------------------
        // 
        // ----------------------------
        System.out.println("\nProduct Titles:");

        cart.stream()
            .map(Product::getTitle)
            .forEach(System.out::println);

        // ----------------------------
        // 
        // 
        // ----------------------------
        double totalAmount = cart.stream()
                .map(product -> product.getPrice() * product.getQty())
                .reduce(0.0, Double::sum);

        System.out.println("\nTotal Cart Amount: " + totalAmount);
    }
}
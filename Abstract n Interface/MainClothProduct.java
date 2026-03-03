abstract class Product {
    protected double cost;
    protected double price;

    public Product(double cost, double price) {
        this.cost = cost;
        this.price = price;
    }

    // Abstract methods
    abstract double calculateTotalCost();
    abstract double calculateProfitMargin();
}

// Electronics product
class ElectronicsProduct extends Product {
    private double warrantyCost;

    public ElectronicsProduct(double cost, double price, double warrantyCost) {
        super(cost, price);
        this.warrantyCost = warrantyCost;
    }

    @Override
    double calculateTotalCost() {
        return cost + warrantyCost;
    }

    @Override
    double calculateProfitMargin() {
        return ((price - cost) / price) * 100;
    }
}

// Clothing product
class ClothingProduct extends Product {
    private double materialCost;

    public ClothingProduct(double cost, double price, double materialCost) {
        super(cost, price);
        this.materialCost = materialCost;
    }

    @Override
    double calculateTotalCost() {
        return cost + materialCost;
    }

    @Override
    double calculateProfitMargin() {
        return ((price - cost) / price) * 100;
    }
}

// Test class
public class MainClothProduct {
    public static void main(String[] args) {
        Product electronics = new ElectronicsProduct(10000, 15000, 1000);
        Product clothing = new ClothingProduct(2000, 3500, 500);

        System.out.println("Electronics Product:");
        System.out.println("Total Cost: " + electronics.calculateTotalCost());
        System.out.println("Profit Margin: " + electronics.calculateProfitMargin() + "%");

        System.out.println();

        System.out.println("Clothing Product:");
        System.out.println("Total Cost: " + clothing.calculateTotalCost());
        System.out.println("Profit Margin: " + clothing.calculateProfitMargin() + "%");
    }
}
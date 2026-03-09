import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==================== ABSTRACT CLASS PRODUCT ====================
abstract class Product {
    // Encapsulation: private attributes
    private String id;
    private String name;
    private double price;
    private int quantity;

    // Constructor
    public Product(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Public getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Abstract method (Abstraction)
    public abstract double calculateValue();

    // Overridden toString (will be used polymorphically)
    @Override
    public String toString() {
        return String.format("ID: %s, Name: %s, Price: %.2f, Quantity: %d",
                id, name, price, quantity);
    }
}

// ==================== SUBCLASS ELECTRONICPRODUCT ====================
class ElectronicProduct extends Product {
    private int warrantyMonths; // additional attribute

    public ElectronicProduct(String id, String name, double price, int quantity, int warrantyMonths) {
        super(id, name, price, quantity);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) { this.warrantyMonths = warrantyMonths; }

    // Method overriding (Polymorphism)
    @Override
    public double calculateValue() {
        // Simple calculation: price * quantity
        return getPrice() * getQuantity();
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Warranty: %d months", warrantyMonths);
    }
}

// ==================== SUBCLASS CLOTHINGPRODUCT ====================
class ClothingProduct extends Product {
    private String size; // additional attribute

    public ClothingProduct(String id, String name, double price, int quantity, String size) {
        super(id, name, price, quantity);
        this.size = size;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    // Method overriding (Polymorphism)
    @Override
    public double calculateValue() {
        return getPrice() * getQuantity();
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Size: %s", size);
    }
}

// ==================== MAIN APPLICATION CLASS ====================
public class InventoryManagementApp {
    private static List<Product> inventory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> addProduct();
                case 2 -> displayAllProducts();
                case 3 -> calculateTotalInventoryValue();
                case 4 -> updateProductQuantity();
                case 5 -> removeProduct();
                case 6 -> searchProductById();
                case 7 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
    }

    // Display menu
    private static void printMenu() {
        System.out.println("\n=== Inventory Management System ===");
        System.out.println("1. Add Product");
        System.out.println("2. Display All Products");
        System.out.println("3. Calculate Total Inventory Value");
        System.out.println("4. Update Product Quantity");
        System.out.println("5. Remove Product");
        System.out.println("6. Search Product by ID");
        System.out.println("7. Exit");
    }

    // Add a product (creates objects)
    private static void addProduct() {
        System.out.println("\nSelect product type:");
        System.out.println("1. Electronic");
        System.out.println("2. Clothing");
        int type = getIntInput("Enter choice: ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid type.");
            return;
        }

        String id = getStringInput("Enter product ID: ");
        if (findProductById(id) != null) {
            System.out.println("Product ID already exists.");
            return;
        }

        String name = getStringInput("Enter product name: ");
        double price = getDoubleInput("Enter price: ");
        int quantity = getIntInput("Enter quantity: ");

        if (type == 1) {
            int warranty = getIntInput("Enter warranty (months): ");
            ElectronicProduct ep = new ElectronicProduct(id, name, price, quantity, warranty);
            inventory.add(ep);
            System.out.println("Electronic product added.");
        } else {
            String size = getStringInput("Enter size (e.g., S, M, L, XL): ");
            ClothingProduct cp = new ClothingProduct(id, name, price, quantity, size);
            inventory.add(cp);
            System.out.println("Clothing product added.");
        }
    }

    // Display all products (runtime polymorphism via superclass references)
    private static void displayAllProducts() {
        if (inventory.isEmpty()) {
            System.out.println("\nInventory is empty.");
            return;
        }
        System.out.println("\n--- Product List ---");
        for (Product p : inventory) {
            System.out.println(p);                     // polymorphic toString
            System.out.println("  Inventory Value: $" + p.calculateValue()); // polymorphic calculateValue
        }
    }

    // Calculate total value using polymorphic calculateValue()
    private static void calculateTotalInventoryValue() {
        double total = 0;
        for (Product p : inventory) {
            total += p.calculateValue();
        }
        System.out.printf("\nTotal inventory value: $%.2f\n", total);
    }

    // Update quantity of a product
    private static void updateProductQuantity() {
        String id = getStringInput("Enter product ID to update: ");
        Product p = findProductById(id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        int newQty = getIntInput("Enter new quantity: ");
        p.setQuantity(newQty);
        System.out.println("Quantity updated.");
    }

    // Remove a product
    private static void removeProduct() {
        String id = getStringInput("Enter product ID to remove: ");
        Product p = findProductById(id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        inventory.remove(p);
        System.out.println("Product removed.");
    }

    // Search for a product by ID
    private static void searchProductById() {
        String id = getStringInput("Enter product ID: ");
        Product p = findProductById(id);
        if (p == null) {
            System.out.println("Product not found.");
        } else {
            System.out.println(p);
            System.out.println("  Inventory Value: $" + p.calculateValue());
        }
    }

    // Helper: find product by ID
    private static Product findProductById(String id) {
        for (Product p : inventory) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // ========== Input helper methods ==========
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return value;
    }

    private static double getDoubleInput(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return value;
    }
}

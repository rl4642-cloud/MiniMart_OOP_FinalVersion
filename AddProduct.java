import java.util.ArrayList;
import java.util.Scanner;

public class AddProduct {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = mart.getProducts();

        System.out.println("\nMain Window --> Inventory Overview --> Add a new product window: (Enter the following information)");
        System.out.println("================================================");

        System.out.print("Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Purchase Price (cost per unit): $");
        double purchasePrice;
        try {
            purchasePrice = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format. Please enter a valid number.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        System.out.print("Selling Price (retail per unit): $");
        double sellingPrice;
        try {
            sellingPrice = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format. Please enter a valid number.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        // Initial stock quantity is always 0 for new products
        int stockQuantity = 0;

        System.out.print("Low Stock Threshold: ");
        int lowStockThreshold;
        try {
            lowStockThreshold = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid threshold format. Please enter a valid number.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        // Create new product with initial stock of 0
        Product newProduct = new Product(name, purchasePrice, sellingPrice, stockQuantity, lowStockThreshold);
        products.add(newProduct);

        // Save to file
        mart.persistProducts();

        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("Product added successfully!");
        System.out.println("Press Enter to continue");
        scanner.nextLine();
    }
}



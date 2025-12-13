import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class AddProduct {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = Product.getProductsList();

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

        // Save to file
        saveProducts();

        System.out.println("------------------------------------------------------------------------------------");
        System.out.println("Product added successfully!");
        System.out.println("Press Enter to continue");
        scanner.nextLine();
    }

    public static ArrayList<Product> loadProducts() {
        ArrayList<Product> products = new ArrayList<>();
        // Ensure static list starts clean before loading
        Product.setProductsList(new ArrayList<>());
        File file = new File("products.bin");
        if (!file.exists()) {
            System.out.println("No existing products file found. Starting with empty product catalog.");
            Product.setProductsList(products);
            return products;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            int productCount = ois.readInt();
            Product.setProductCount(productCount);
            int nextId = ois.readInt();
            Product.setNextId(nextId);
            for (int i = 0; i < productCount; i++) {
                Product product = (Product) ois.readObject();
                products.add(product);
            }
            System.out.println("Loaded " + productCount + " products from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading products from file: " + e.getMessage());
            System.out.println("Starting with empty product catalog.");
        }
        Product.setProductsList(products);
        return products;
    }

    public static void saveProducts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("products.bin"))) {
            ArrayList<Product> products = Product.getProductsList();
            oos.writeInt(products.size());
            oos.writeInt(Product.getNextId());
            for (Product product : products) {
                oos.writeObject(product);
            }
            oos.flush();
        } catch (IOException e) {
            System.out.println("Error saving products to file: " + e.getMessage());
        }
    }
}



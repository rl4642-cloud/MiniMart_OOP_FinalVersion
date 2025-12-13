import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class DisplayInventoryOverview {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();

        while (true) {
            System.out.println("\nMain Window --> Inventory Overview");
            System.out.println("================");

            ArrayList<Product> products = Product.getProductsList();
            if (products.isEmpty()) {
                System.out.println("No products in the catalog.");
            } else {
                // Sort products by name
                ArrayList<Product> sortedProducts = new ArrayList<>(products);
                sortedProducts.sort(Comparator.comparing(Product::getName));

                System.out.println("------------------------------------------------------------------------------------------------------------------------");
                System.out.printf("%-3s | %-20s | %-12s | %-12s | %-8s | %-8s | %s%n",
                        "ID", "Name", "Purchase Price", "Selling Price", "Stock", "Threshold", "Status");
                System.out.println("------------------------------------------------------------------------------------------------------------------------");

                for (Product product : sortedProducts) {
                    product.displayProduct();
                }

                System.out.println("------------------------------------------------------------------------------------------------------------------------");

                // Display low stock alerts
                ArrayList<Product> lowStockProducts = new ArrayList<>();
                for (Product product : products) {
                    if (product.isLowStock()) {
                        lowStockProducts.add(product);
                    }
                }

                if (!lowStockProducts.isEmpty()) {
                    System.out.println("\n*** LOW STOCK ALERT ***");
                    System.out.println("The following products are below their threshold:");
                    for (Product product : lowStockProducts) {
                        System.out.println("  - " + product.getName() + " (ID: " + product.getId() +
                                ", Stock: " + product.getStockQuantity() +
                                ", Threshold: " + product.getLowStockThreshold() + ")");
                    }
                }
            }

            // Show submenu for operations
            displayInventorySubMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new AddProduct().run(mart);
                    break;
                case "2":
                    new EditProduct().run(mart);
                    break;
                case "3":
                    new DeleteProduct().run(mart);
                    break;
                case "4":
                    new RecordPurchase().run(mart);
                    break;
                case "5":
                    new RecordSale().run(mart);
                    break;
                case "6":
                    return; // Go back to main menu
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    System.out.println("Press Enter to continue...");
                    scanner.nextLine();
            }
        }
    }

    private void displayInventorySubMenu() {
        System.out.println("\nChoose one of the following options:");
        System.out.println("(1) Add a new product");
        System.out.println("(2) Edit product information");
        System.out.println("(3) Delete a product");
        System.out.println("(4) Record purchase (restocking)");
        System.out.println("(5) Record sale");
        System.out.println("(6) Back to Main Window");
        System.out.print("Enter Your Choice: ");
    }
}



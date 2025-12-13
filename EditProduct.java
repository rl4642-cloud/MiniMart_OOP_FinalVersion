import java.util.ArrayList;
import java.util.Scanner;

public class EditProduct {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = Product.getProductsList();

        System.out.println("\nMain Window --> Inventory Overview --> Edit product window");
        System.out.println("================");

        if (products.isEmpty()) {
            System.out.println("No products in the catalog.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        System.out.print("\nEnter the Product ID to edit: ");

        try {
            int productId = Integer.parseInt(scanner.nextLine().trim());
            Product product = findProductById(productId);

            if (product == null) {
                System.out.println("Product with ID " + productId + " not found.");
                System.out.println("Press Enter to continue");
                scanner.nextLine();
                return;
            }

            System.out.println("\nCurrent product information:");
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Purchase Price: $" + product.getPurchasePrice());
            System.out.println("Selling Price: $" + product.getSellingPrice());
            System.out.println("Stock Quantity: " + product.getStockQuantity());
            System.out.println("Low Stock Threshold: " + product.getLowStockThreshold());
            System.out.println("\nEnter new information (press Enter to keep current value):");

            System.out.print("Product Name [" + product.getName() + "]: ");
            String name = scanner.nextLine();
            if (!name.trim().isEmpty()) {
                product.setName(name);
            }

            System.out.print("Purchase Price [" + product.getPurchasePrice() + "]: $");
            String purchasePriceStr = scanner.nextLine();
            if (!purchasePriceStr.trim().isEmpty()) {
                try {
                    product.setPurchasePrice(Double.parseDouble(purchasePriceStr.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price format. Keeping current value.");
                }
            }

            System.out.print("Selling Price [" + product.getSellingPrice() + "]: $");
            String sellingPriceStr = scanner.nextLine();
            if (!sellingPriceStr.trim().isEmpty()) {
                try {
                    product.setSellingPrice(Double.parseDouble(sellingPriceStr.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price format. Keeping current value.");
                }
            }

            System.out.print("Stock Quantity [" + product.getStockQuantity() + "]: ");
            String stockStr = scanner.nextLine();
            if (!stockStr.trim().isEmpty()) {
                try {
                    product.setStockQuantity(Integer.parseInt(stockStr.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid quantity format. Keeping current value.");
                }
            }

            System.out.print("Low Stock Threshold [" + product.getLowStockThreshold() + "]: ");
            String thresholdStr = scanner.nextLine();
            if (!thresholdStr.trim().isEmpty()) {
                try {
                    product.setLowStockThreshold(Integer.parseInt(thresholdStr.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid threshold format. Keeping current value.");
                }
            }

            // Save to file
            AddProduct.saveProducts();

            System.out.println("------------------------------------------------------------------------------------");
            System.out.println("Product updated successfully....Press Enter to continue");
            scanner.nextLine();
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter a number.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
        }
    }

    private Product findProductById(int id) {
        for (Product product : Product.getProductsList()) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
}



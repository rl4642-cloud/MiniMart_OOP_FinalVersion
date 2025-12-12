import java.util.ArrayList;
import java.util.Scanner;

public class RecordPurchase {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = mart.getProducts();
        ArrayList<Transaction> transactions = mart.getTransactions();

        System.out.println("\nMain Window --> Inventory Overview --> Record Purchase (Restocking) window");
        System.out.println("================");

        if (products.isEmpty()) {
            System.out.println("No products in the catalog. Please add products first.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        System.out.print("\nEnter the Product ID: ");

        try {
            int productId = Integer.parseInt(scanner.nextLine().trim());
            Product product = mart.getProductById(productId);

            if (product == null) {
                System.out.println("Product with ID " + productId + " not found.");
                System.out.println("Press Enter to continue");
                scanner.nextLine();
                return;
            }

            System.out.print("Enter the quantity to purchase: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            if (quantity <= 0) {
                System.out.println("Quantity must be positive.");
                System.out.println("Press Enter to continue");
                scanner.nextLine();
                return;
            }

            // Increase stock
            product.increaseStock(quantity);

            // Record transaction
            Transaction purchase = new Transaction(
                    Transaction.TransactionType.PURCHASE,
                    product.getId(),
                    product.getName(),
                    quantity,
                    product.getPurchasePrice()
            );
            transactions.add(purchase);

            // Save to files
            mart.persistProducts();
            mart.persistTransactions();

            System.out.println("------------------------------------------------------------------------------------");
            System.out.println("Purchase recorded successfully!");
            System.out.println("Product: " + product.getName());
            System.out.println("Quantity: " + quantity);
            System.out.println("Unit Price: $" + product.getPurchasePrice());
            System.out.println("Total Cost: $" + (quantity * product.getPurchasePrice()));
            System.out.println("New Stock Level: " + product.getStockQuantity());
            System.out.println("Press Enter to continue");
            scanner.nextLine();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format. Please enter valid numbers.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
        }
    }
}



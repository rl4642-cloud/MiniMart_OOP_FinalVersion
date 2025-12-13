import java.util.ArrayList;
import java.util.Scanner;

public class RecordPurchase {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = Product.getProductsList();
        ArrayList<Transaction> transactions = Transaction.getTransactionsList();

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
            Product product = findProductById(productId);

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
            new Transaction(
                    Transaction.TransactionType.PURCHASE,
                    product.getId(),
                    product.getName(),
                    quantity,
                    product.getPurchasePrice(),
                    product.getPurchasePrice() // cost = purchase price
            );

            // Save to files
            AddProduct.saveProducts();
            DisplayAllTransactions.saveTransactions();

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

    private Product findProductById(int id) {
        for (Product product : Product.getProductsList()) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
}



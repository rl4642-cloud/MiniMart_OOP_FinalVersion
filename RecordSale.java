import java.util.ArrayList;
import java.util.Scanner;

public class RecordSale {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = Product.getProductsList();
        ArrayList<Transaction> transactions = Transaction.getTransactionsList();

        System.out.println("\nMain Window --> Inventory Overview --> Record Sale window");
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

            System.out.print("Enter the quantity to sell: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            if (quantity <= 0) {
                System.out.println("Quantity must be positive.");
                System.out.println("Press Enter to continue");
                scanner.nextLine();
                return;
            }

            // Check stock availability
            if (product.getStockQuantity() < quantity) {
                System.out.println("------------------------------------------------------------------------------------");
                System.out.println("ERROR: Insufficient stock!");
                System.out.println("Available stock: " + product.getStockQuantity());
                System.out.println("Requested quantity: " + quantity);
                System.out.println("Sale rejected. Please adjust the quantity or restock the product.");
                System.out.println("Press Enter to continue");
                scanner.nextLine();
                return;
            }

            // Decrease stock
            product.decreaseStock(quantity);

            // Calculate revenue and profit
            double revenue = quantity * product.getSellingPrice();
            double profit = quantity * (product.getSellingPrice() - product.getPurchasePrice());

            // Record transaction
            new Transaction(
                    Transaction.TransactionType.SALE,
                    product.getId(),
                    product.getName(),
                    quantity,
                    product.getSellingPrice(),
                    product.getPurchasePrice() // capture cost at time of sale
            );

            // Save to files
            AddProduct.saveProducts();
            DisplayAllTransactions.saveTransactions();

            System.out.println("------------------------------------------------------------------------------------");
            System.out.println("Sale recorded successfully!");
            System.out.println("Product: " + product.getName());
            System.out.println("Quantity: " + quantity);
            System.out.println("Unit Selling Price: $" + product.getSellingPrice());
            System.out.println("Revenue: $" + revenue);
            System.out.println("Profit for this sale: $" + profit);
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



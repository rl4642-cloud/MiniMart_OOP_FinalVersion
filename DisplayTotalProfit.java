import java.util.ArrayList;
import java.util.Scanner;

public class DisplayTotalProfit {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Transaction> transactions = Transaction.getTransactionsList();

        System.out.println("\nMain Window --> Total Profit Report");
        System.out.println("================");

        double totalProfit = 0.0;
        int saleCount = 0;

        // Calculate profit from all sale transactions
        for (Transaction transaction : transactions) {
            if (transaction.getType() == Transaction.TransactionType.SALE) {
                double cost = transaction.getCostPrice();
                // backward compatibility: if cost not stored (old data), try product lookup
                if (cost <= 0) {
                    Product product = findProductById(transaction.getProductId());
                    if (product != null) {
                        cost = product.getPurchasePrice();
                    }
                }
                double profit = transaction.getQuantity() *
                        (transaction.getUnitPrice() - cost);
                totalProfit += profit;
                saleCount++;
            }
        }

        System.out.println("---------------------------------------------------------------------------------------------------");
        System.out.println("Total Number of Sales: " + saleCount);
        System.out.println("Total Profit: $" + String.format("%.2f", totalProfit));
        System.out.println("---------------------------------------------------------------------------------------------------");

        if (saleCount > 0) {
            System.out.println("\nSale Transactions:");
            System.out.println("------------------------------------------------------------------------------------------------------------------------");
            System.out.printf("%-3s | %-10s | %-3s | %-20s | %-8s | %-12s | %-12s%n",
                    "ID", "Type", "PID", "Product Name", "Quantity", "Unit Price", "Total");
            System.out.println("------------------------------------------------------------------------------------------------------------------------");

            for (Transaction transaction : transactions) {
                if (transaction.getType() == Transaction.TransactionType.SALE) {
                    transaction.displayTransaction();
                }
            }
            System.out.println("------------------------------------------------------------------------------------------------------------------------");
        }

        System.out.println("\nPress Enter to continue");
        scanner.nextLine();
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



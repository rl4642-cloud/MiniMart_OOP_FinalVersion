import java.util.ArrayList;
import java.util.Scanner;

public class DisplayAllTransactions {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Transaction> transactions = mart.getTransactions();

        System.out.println("\nMain Window --> View All Transactions");
        System.out.println("================");

        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        // Count transactions by type
        int purchaseCount = 0;
        int saleCount = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getType() == Transaction.TransactionType.PURCHASE) {
                purchaseCount++;
            } else {
                saleCount++;
            }
        }

        System.out.println("Total Transactions: " + transactions.size() + " (Purchases: " + purchaseCount + ", Sales: " + saleCount + ")");
        System.out.println("\nAll Transactions:");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-3s | %-10s | %-3s | %-20s | %-8s | %-12s | %-12s%n",
                "ID", "Type", "PID", "Product Name", "Quantity", "Unit Price", "Total");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }

        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.println("\nPress Enter to continue");
        scanner.nextLine();
    }
}



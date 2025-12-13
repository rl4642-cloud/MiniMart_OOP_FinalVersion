import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class DisplayAllTransactions {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Transaction> transactions = Transaction.getTransactionsList();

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

    public static ArrayList<Transaction> loadTransactions() {
        ArrayList<Transaction> transactions = new ArrayList<>();
        // Ensure static list starts clean before loading
        Transaction.setTransactionsList(new ArrayList<>());
        File file = new File("transactions.bin");
        if (!file.exists()) {
            Transaction.setTransactionsList(transactions);
            return transactions; // No transactions file is okay
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            int transactionCount = ois.readInt();
            Transaction.setTransactionCount(transactionCount);
            int nextTransactionId = ois.readInt();
            Transaction.setNextTransactionId(nextTransactionId);
            for (int i = 0; i < transactionCount; i++) {
                Transaction transaction = (Transaction) ois.readObject();
                transactions.add(transaction);
            }
            System.out.println("Loaded " + transactionCount + " transactions from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading transactions from file: " + e.getMessage());
        }
        Transaction.setTransactionsList(transactions);
        return transactions;
    }

    public static void saveTransactions() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("transactions.bin"))) {
            ArrayList<Transaction> transactions = Transaction.getTransactionsList();
            oos.writeInt(transactions.size());
            oos.writeInt(Transaction.getNextTransactionId());
            for (Transaction transaction : transactions) {
                oos.writeObject(transaction);
            }
            oos.flush();
        } catch (IOException e) {
            System.out.println("Error saving transactions to file: " + e.getMessage());
        }
    }
}



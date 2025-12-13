import java.util.*;

/**
 * MiniMart class to manage products, purchases, sales, and inventory
 */
public class MiniMart {
    private ArrayList<Product> products;
    private ArrayList<Transaction> transactions;
    private Scanner scanner;
    
    /**
     * Constructor to initialize the MiniMart system
     */
    public MiniMart() {
        this.scanner = new Scanner(System.in);
        this.products = AddProduct.loadProducts();
        this.transactions = DisplayAllTransactions.loadTransactions();
    }

    // =========================
    // Getters / helper methods
    // =========================
    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public Scanner getScanner() {
        return scanner;
    }
    /**
     * Display the main menu and handle user choices
     */
    public void run() {
        while (true) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    new DisplayInventoryOverview().run(this);
                    break;
                case "2":
                    new DisplayTotalProfit().run(this);
                    break;
                case "3":
                    new DisplayAllTransactions().run(this);
                    break;
                case "4":
                    System.out.println("Thank you for using MiniMart. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
                    System.out.println("Press Enter to continue...");
                    scanner.nextLine();
            }
        }
    }
    
    /**
     * Display the main menu
     */
    private void displayMainMenu() {
        System.out.println("\nMain Window:");
        System.out.println("============");
        System.out.println("Choose one of the following options:");
        System.out.println("(1) Display inventory overview");
        System.out.println("(2) Display total profit report");
        System.out.println("(3) View all transactions");
        System.out.println("(4) Quit");
        System.out.print("Enter Your Choice: ");
    }
    
    
    /**
     * Close the scanner when done
     */
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}


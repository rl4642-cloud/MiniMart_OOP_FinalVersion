import java.io.*;
import java.util.*;

/**
 * MiniMart class to manage products, purchases, sales, and inventory
 */
public class MiniMart {
    private ArrayList<Product> products;
    private ArrayList<Transaction> transactions;
    private static final String PRODUCTS_FILE = "products.bin";
    private static final String TRANSACTIONS_FILE = "transactions.bin";
    private Scanner scanner;
    
    /**
     * Constructor to initialize the MiniMart system
     */
    public MiniMart() {
        this.products = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        loadData();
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

    public void persistProducts() {
        saveProducts();
    }

    public void persistTransactions() {
        saveTransactions();
    }

    public Product getProductById(int id) {
        return findProductById(id);
    }

    public void showInventorySubMenu() {
        displayInventorySubMenu();
    }
    
    /**
     * Load products and transactions from data files
     */
    private void loadData() {
        loadProducts();
        loadTransactions();
    }
    
    /**
     * Load products from the data file
     */
    private void loadProducts() {
        File file = new File(PRODUCTS_FILE);
        if (!file.exists()) {
            System.out.println("No existing products file found. Starting with empty product catalog.");
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(PRODUCTS_FILE))) {
            // Read the number of products
            int productCount = ois.readInt();
            Product.setProductCount(productCount);
            
            // Read the next ID
            int nextId = ois.readInt();
            Product.setNextId(nextId);
            
            // Read products
            for (int i = 0; i < productCount; i++) {
                Product product = (Product) ois.readObject();
                products.add(product);
            }
            
            System.out.println("Loaded " + productCount + " products from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading products from file: " + e.getMessage());
            System.out.println("Starting with empty product catalog.");
        }
    }
    
    /**
     * Load transactions from the data file
     */
    private void loadTransactions() {
        File file = new File(TRANSACTIONS_FILE);
        if (!file.exists()) {
            return; // No transactions file is okay
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(TRANSACTIONS_FILE))) {
            // Read the number of transactions
            int transactionCount = ois.readInt();
            Transaction.setTransactionCount(transactionCount);
            
            // Read the next transaction ID
            int nextTransactionId = ois.readInt();
            Transaction.setNextTransactionId(nextTransactionId);
            
            // Read transactions
            for (int i = 0; i < transactionCount; i++) {
                Transaction transaction = (Transaction) ois.readObject();
                transactions.add(transaction);
            }
            
            System.out.println("Loaded " + transactionCount + " transactions from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading transactions from file: " + e.getMessage());
        }
    }
    
    /**
     * Save products to the data file
     */
    private void saveProducts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PRODUCTS_FILE))) {
            // Write the number of products
            oos.writeInt(products.size());
            
            // Write the next ID
            oos.writeInt(Product.getNextId());
            
            // Write all products
            for (Product product : products) {
                oos.writeObject(product);
            }
            
            oos.flush();
        } catch (IOException e) {
            System.out.println("Error saving products to file: " + e.getMessage());
        }
    }
    
    /**
     * Save transactions to the data file
     */
    private void saveTransactions() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(TRANSACTIONS_FILE))) {
            // Write the number of transactions
            oos.writeInt(transactions.size());
            
            // Write the next transaction ID
            oos.writeInt(Transaction.getNextTransactionId());
            
            // Write all transactions
            for (Transaction transaction : transactions) {
                oos.writeObject(transaction);
            }
            
            oos.flush();
        } catch (IOException e) {
            System.out.println("Error saving transactions to file: " + e.getMessage());
        }
    }
    
    /**
     * Add a new product to the catalog
     */
    public void addProduct() {
        new AddProduct().run(this);
    }
    
    /**
     * Edit an existing product
     */
    public void editProduct() {
        new EditProduct().run(this);
    }
    
    /**
     * Delete a product from the catalog
     */
    public void deleteProduct() {
        new DeleteProduct().run(this);
    }
    
    /**
     * Record a purchase (restocking) operation
     */
    public void recordPurchase() {
        new RecordPurchase().run(this);
    }
    
    /**
     * Record a sale operation
     */
    public void recordSale() {
        new RecordSale().run(this);
    }
    
    /**
     * Display inventory overview and show submenu for operations
     */
    public void displayInventoryOverview() {
        new DisplayInventoryOverview().run(this);
    }
    
    /**
     * Display submenu for inventory operations
     */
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
    
    /**
     * Calculate and display total profit
     */
    public void displayTotalProfit() {
        new DisplayTotalProfit().run(this);
    }
    
    /**
     * Display all products
     */
    private void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products in the catalog.");
            return;
        }
        
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-3s | %-20s | %-12s | %-12s | %-8s | %-8s | %s%n", 
                         "ID", "Name", "Purchase Price", "Selling Price", "Stock", "Threshold", "Status");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        
        for (Product product : products) {
            product.displayProduct();
        }
        
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
    }
    
    /**
     * Find a product by ID
     * @param id Product ID
     * @return Product object or null if not found
     */
    private Product findProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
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
                    displayInventoryOverview();
                    break;
                case "2":
                    displayTotalProfit();
                    break;
                case "3":
                    displayAllTransactions();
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
     * Display all transactions (both purchase and sale)
     */
    public void displayAllTransactions() {
        new DisplayAllTransactions().run(this);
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


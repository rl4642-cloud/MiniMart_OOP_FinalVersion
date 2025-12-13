import java.util.ArrayList;
import java.util.Scanner;

public class DeleteProduct {
    public void run(MiniMart mart) {
        Scanner scanner = mart.getScanner();
        ArrayList<Product> products = Product.getProductsList();

        System.out.println("\nMain Window --> Inventory Overview --> Delete product window");
        System.out.println("================");

        if (products.isEmpty()) {
            System.out.println("No products in the catalog.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
            return;
        }

        System.out.print("\nEnter the Product ID to delete: ");

        try {
            int productId = Integer.parseInt(scanner.nextLine().trim());

            // Find and remove the product
            boolean removed = false;
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getId() == productId) {
                    products.remove(i);
                    removed = true;
                    break;
                }
            }

            if (removed) {
                AddProduct.saveProducts(); // Save changes to file
                System.out.println("Product deleted successfully....Press Enter to continue");
                scanner.nextLine();
            } else {
                System.out.println("Product with ID " + productId + " not found.");
                System.out.println("Press Enter to continue");
                scanner.nextLine();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter a number.");
            System.out.println("Press Enter to continue");
            scanner.nextLine();
        }
    }
}



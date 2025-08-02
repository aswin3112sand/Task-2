import java.util.Scanner;

// Not public class, just data class
class ProductData {
    int pid;
    double price;
    int quantity;

    // Constructor
    public ProductData(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }
}

// File name must be Product.java
public class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ProductData[] products = new ProductData[5];

        // Input 5 products
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter details for product " + (i + 1));
            System.out.print("Product ID: ");
            int pid = sc.nextInt();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();

            products[i] = new ProductData(pid, price, quantity);
        }

        // Find highest price
        double maxPrice = products[0].price;
        int maxPid = products[0].pid;

        for (int i = 1; i < products.length; i++) {
            if (products[i].price > maxPrice) {
                maxPrice = products[i].price;
                maxPid = products[i].pid;
            }
        }

        System.out.println("\nProduct with highest price:");
        System.out.println("Product ID: " + maxPid + ", Price: " + maxPrice);

        // Calculate total amount spent
        double totalAmount = calculateTotal(products);
        System.out.println("Total amount spent on all products: Rs. " + totalAmount);

        sc.close();
    }

    // Method to calculate total
    public static double calculateTotal(ProductData[] products) {
        double total = 0;
        for (ProductData p : products) {
            total += p.price * p.quantity;
        }
        return total;
    }
}

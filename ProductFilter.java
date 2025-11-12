import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductFilter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Setup: Create an ArrayList of Product objects
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 75000.00));
        products.add(new Product("Phone", 35000.00));
        products.add(new Product("Headphones", 2500.00));
        products.add(new Product("Smart Watch", 12000.00));
        products.add(new Product("Keyboard", 1500.00));
        products.add(new Product("Monitor", 8000.00));

        // Ask the user for a price value
        System.out.print("Enter a price value to filter expensive products: ");
        double limit = input.nextDouble();
        input.close();

        // Activity: Use stream() + filter() + count()
        long count = products.stream()
                .filter(p -> p.price > limit)
                .count();

        // Output the result
        System.out.println("Number of products with price greater than " + limit + ": " + count);
    }
}

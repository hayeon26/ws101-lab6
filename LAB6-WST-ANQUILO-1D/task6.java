import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 50000));
        products.add(new Product("Phone", 30000));
        products.add(new Product("Tablet", 15000));
        products.add(new Product("Headphones", 2000));

        System.out.print("Enter minimum price: ");
        double minPrice = sc.nextDouble();

        long count = products.stream()
                .filter(p -> p.price > minPrice)
                .count();

        System.out.println("Number of products above " + minPrice + ": " + count);
    }
}
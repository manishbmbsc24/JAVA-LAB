import java.util.*;

class Product {
    String name;
    double price;
    Product(String n, double p) { name = n; price = p; }
    public String toString() { return name + " - $" + price; }
}

public class Lab11_LambdaSort {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1000));
        products.add(new Product("Phone", 700));
        products.add(new Product("Tablet", 500));

        System.out.println("Sorted by Price:");
        products.sort((p1, p2) -> Double.compare(p1.price, p2.price));
        products.forEach(System.out::println);

        System.out.println("\nSorted by Name:");
        products.sort((p1, p2) -> p1.name.compareTo(p2.name));
        products.forEach(System.out::println);
    }
}

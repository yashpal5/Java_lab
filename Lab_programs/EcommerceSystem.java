/*Create an e-commerce system using method overriding.
    • Create a base class Product with attributes like id, name, and price.
    • Define a method calculateDiscount() in the Product class.
    • Create subclasses like Electronics, Clothing, and Groceries, each overriding calculateDiscount() to implement category-specific discount logic.
    • In the main class, create a list of products using polymorphism, and calculate the final bill amount.*/

import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // To be overridden
    double calculateDiscount() {
        return 0;
    }

    double finalPrice() {
        return price - calculateDiscount();
    }
}

// ------------------- Subclasses -------------------

class Electronics extends Product {
    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.10;   // 10% discount
    }
}

class Clothing extends Product {
    Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.20;   // 20% discount
    }
}

class Groceries extends Product {
    Groceries(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.05;   // 5% discount
    }
}

// ------------------- Main Class -------------------

public class EcommerceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for product " + (i + 1));

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();

            System.out.println("Select Product Category:");
            System.out.println("1. Electronics");
            System.out.println("2. Clothing");
            System.out.println("3. Groceries");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            Product p;

            switch (choice) {
                case 1:
                    p = new Electronics(id, name, price);
                    break;
                case 2:
                    p = new Clothing(id, name, price);
                    break;
                case 3:
                    p = new Groceries(id, name, price);
                    break;
                default:
                    System.out.println("Invalid category! Adding as normal product.");
                    p = new Product(id, name, price);
            }

            cart.add(p);
        }

        // ------------------- BILL PRINTING -------------------

        double totalBill = 0;
        System.out.println("\n------------ BILL DETAILS ------------");

        for (Product p : cart) {
            double discount = p.calculateDiscount();
            double finalPrice = p.finalPrice();

            System.out.println("Product: " + p.name);
            System.out.println("Category: " + p.getClass().getSimpleName());
            System.out.println("Original Price: " + p.price);
            System.out.println("Discount: " + discount);
            System.out.println("Final Price: " + finalPrice);
            System.out.println("--------------------------------------");

            totalBill += finalPrice;
        }

        System.out.println("TOTAL BILL AMOUNT: " + totalBill);

        sc.close();
    }
}


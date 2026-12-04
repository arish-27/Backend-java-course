package constructor;

class Product {

    int productId;
    String productName;
    double price;

    Product() {
        productId = 0;
        productName = "Unknown";
        price = 0.0;
    }

    
    Product(int id, String name) {
        productId = id;
        productName = name;
        price = 100.0;
    }

    
    Product(int id, String name, double p) {
        productId = id;
        productName = name;
        price = p;
    }

    void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

public class task_4_constructor {
    public static void main(String[] args) {

        Product p1 = new Product();

        Product p2 = new Product(101, "Laptop");

        Product p3 = new Product(102, "Mobile", 25000.0);

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
    }
}

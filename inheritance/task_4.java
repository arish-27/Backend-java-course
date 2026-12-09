package inheritance;

public class task_4 {

    static class Product {
        int productId;
        double price;

        Product(int productId, double price) {
            this.productId = productId;
            this.price = price;
        }
    }

    static class Electronics extends Product {
        Electronics(int productId, double price) {
            super(productId, price);
        }

        void displayCategory() {
            System.out.println("Category: Electronics");
            System.out.println("Product ID: " + productId);
            System.out.println("Price: " + price);
        }
    }

    static class Clothing extends Product {
        Clothing(int productId, double price) {
            super(productId, price);
        }

        void displayCategory() {
            System.out.println("Category: Clothing");
            System.out.println("Product ID: " + productId);
            System.out.println("Price: " + price);
        }
    }

    static class Books extends Product {
        Books(int productId, double price) {
            super(productId, price);
        }

        void displayCategory() {
            System.out.println("Category: Books");
            System.out.println("Product ID: " + productId);
            System.out.println("Price: " + price);
        }
    }

    public static void main(String[] args) {
        Electronics e = new Electronics(101, 25000);
        Clothing c = new Clothing(102, 1200);
        Books b = new Books(103, 450);

        e.displayCategory();
        System.out.println();
        c.displayCategory();
        System.out.println();
        b.displayCategory();
    }
}

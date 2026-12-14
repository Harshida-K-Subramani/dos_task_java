class Product {
    String name;
    double price;
    int quantity;

    void display() {
        double total = price * quantity;

        System.out.println("Product: " + name);
        System.out.println("Total Value: " + total);
    }

    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product();
        Product p3 = new Product();

        p1.name = "Pen";
        p1.price = 10;
        p1.quantity = 5;

        p2.name = "Book";
        p2.price = 50;
        p2.quantity = 2;

        p3.name = "Bag";
        p3.price = 500;
        p3.quantity = 1;

        p1.display();
        p2.display();
        p3.display();
    }
}
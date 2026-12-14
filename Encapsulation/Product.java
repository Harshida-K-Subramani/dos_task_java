class Product {
    private double price;

    void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid Price");
        }
    }

    double getPrice() {
        return price;
    }

    public static void main(String[] args) {
        Product p = new Product();

        p.setPrice(500);
        System.out.println("Product Price: " + p.getPrice());

        p.setPrice(-100);
    }
}
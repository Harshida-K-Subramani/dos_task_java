class Car {
    String name;
    double price;

    void display() {
        System.out.println(name + " - " + price);
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car();
        Car c3 = new Car();

        c1.name = "BMW";
        c1.price = 5000000;

        c2.name = "Audi";
        c2.price = 6000000;

        c3.name = "Benz";
        c3.price = 7000000;

        c1.display();
        c2.display();
        c3.display();

        if (c1.price > c2.price && c1.price > c3.price)
            System.out.println("Highest Price: " + c1.name);
        else if (c2.price > c3.price)
            System.out.println("Highest Price: " + c2.name);
        else
            System.out.println("Highest Price: " + c3.name);
    }
}
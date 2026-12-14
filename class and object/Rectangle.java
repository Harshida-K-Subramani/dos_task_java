class Rectangle {
    int length, breadth;

    void calculate() {
        System.out.println("Area: " + (length * breadth));
        System.out.println("Perimeter: " + (2 * (length + breadth)));
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();

        r.length = 10;
        r.breadth = 5;

        r.calculate();
    }
}
class Book {
    String title;
    boolean available = true;

    void issueBook() {
        if (available) {
            System.out.println(title + " is issued.");
            available = false;
        } else {
            System.out.println(title + " is not available.");
        }
    }

    void returnBook() {
        available = true;
        System.out.println(title + " is returned.");
    }

    public static void main(String[] args) {
        Book b = new Book();

        b.title = "Java Programming";

        b.issueBook();
        b.issueBook();
        b.returnBook();
        b.issueBook();
    }
}
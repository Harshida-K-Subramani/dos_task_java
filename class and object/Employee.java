class Employee {
    int id;
    String name;
    double salary;

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.id = 1;
        e1.name = "Arun";
        e1.salary = 25000;

        e2.id = 2;
        e2.name = "Priya";
        e2.salary = 30000;

        e3.id = 3;
        e3.name = "Kumar";
        e3.salary = 35000;

        e1.display();
        e2.display();
        e3.display();
    }
}
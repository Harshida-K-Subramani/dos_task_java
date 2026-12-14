class Employee {
    private double salary;

    void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid Salary");
        }
    }

    double getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        Employee e = new Employee();

        e.setSalary(25000);
        System.out.println("Salary: " + e.getSalary());

        e.setSalary(-5000);
    }
}
class Voter {
    private int age;

    void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    void checkEligibility() {
        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }
    }

    public static void main(String[] args) {
        Voter v = new Voter();

        v.setAge(20);
        v.checkEligibility();

        v.setAge(15);
        v.checkEligibility();
    }
}
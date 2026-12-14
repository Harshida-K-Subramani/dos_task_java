class Student {
    private int mark;

    void setMark(int mark) {
        if (mark >= 0 && mark <= 100) {
            this.mark = mark;
        } else {
            System.out.println("Invalid Mark");
        }
    }

    int getMark() {
        return mark;
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.setMark(85);
        System.out.println("Student Mark: " + s.getMark());

        s.setMark(120);
    }
}
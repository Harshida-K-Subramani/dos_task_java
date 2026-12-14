import java.util.Scanner;
class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        boolean fail = false;
        for (int i = 1; i <= 5; i++) {
            int mark = sc.nextInt();
            total += mark;

            if (mark < 35)
                fail = true;
        }
        double avg = total / 5.0;
        String grade;

        if (avg >= 90)
            grade = "A";
        else if (avg >= 80)
            grade = "B";
        else if (avg >= 70)
            grade = "C";
        else if (avg >= 50)
            grade = "D";
        else
            grade = "Fail";

        if (fail)
            grade = "Fail";

        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (fail ? "Fail" : "Pass"));
    }
}
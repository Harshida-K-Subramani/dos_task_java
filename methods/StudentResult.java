import java.util.Scanner;
class StudentResult {
    static int calculateTotal(int a, int b, int c, int d, int e) {
        return a + b + c + d + e;
    }
    static double calculateAverage(int total) {
        return total / 5.0;
    }
    static String calculateGrade(double avg) {
        if (avg >= 90)
            return "A";
        else if (avg >= 80)
            return "B";
        else if (avg >= 70)
            return "C";
        else if (avg >= 50)
            return "D";
        else
            return "Fail";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int total = calculateTotal(a, b, c, d, e);
        double avg = calculateAverage(total);
        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + calculateGrade(avg));
    }
}
import java.util.Scanner;
import java.util.Arrays;

class AnagramChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine().replace(" ", "").toLowerCase();
        String s2 = sc.nextLine().replace(" ", "").toLowerCase();

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b))
            System.out.println("Both strings are Anagrams");
        else
            System.out.println("Not Anagrams");
    }
}
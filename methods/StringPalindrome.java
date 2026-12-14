import java.util.Scanner;
class StringPalindrome {
    static boolean isPalindrome(String s) {
        String reverse = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reverse = reverse + s.charAt(i);
        }
        return s.equals(reverse);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if (isPalindrome(s))
            System.out.println("Palindrome String");
        else
            System.out.println("Not a Palindrome String");
    }
}
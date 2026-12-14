import java.util.Scanner;
class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 10000;
        int amount = sc.nextInt();
        if (amount <= 0)
            System.out.println("Invalid Withdrawal");
        else if (amount % 100 != 0)
            System.out.println("Invalid Amount");
        else if (amount > balance)
            System.out.println("Insufficient Balance");
        else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
    }
}
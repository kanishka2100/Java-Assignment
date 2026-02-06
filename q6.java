import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter balance: ");
        int balance = sc.nextInt();

        System.out.print("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        if (amount % 100 == 0 && balance - amount >= 1000) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: ₹" + balance);
        } else {
            System.out.println("Withdrawal Failed");
        }
    }
}


import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String username = "admin";
        String password = "1234";

        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter username: ");
            String u = sc.next();

            System.out.print("Enter password: ");
            String p = sc.next();

            if (u.equals(username) && p.equals(password)) {
                System.out.println("Login Successful");
                return;
            } else {
                attempts++;
                System.out.println("Wrong credentials");
            }
        }

        System.out.println("Account Locked");
    }
}

import java.util.*;

public class ATM {
    private static double balance = 5000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + balance);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    try {
                        double amt = Double.parseDouble(sc.nextLine());
                        if (amt <= 0) throw new Exception();
                        balance += amt;
                        System.out.println("Deposited: " + amt);
                    } catch (Exception e) {
                        System.out.println("Invalid amount");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    try {
                        double amt = Double.parseDouble(sc.nextLine());
                        if (amt <= 0 || amt > balance) throw new Exception();
                        balance -= amt;
                        System.out.println("Withdrawn: " + amt);
                    } catch (Exception e) {
                        System.out.println("Invalid transaction");
                    }
                    break;

                case 4:
                    System.out.println("Thank you");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BankService bank = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bank Account Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();
                        bank.createAccount(accNo, name);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        System.out.print("Enter Amount: ");
                        double dep = sc.nextDouble();
                        bank.deposit(accNo, dep);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        System.out.print("Enter Amount: ");
                        double wit = sc.nextDouble();
                        bank.withdraw(accNo, wit);
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        bank.checkBalance(accNo);
                        break;

                    case 5:
                        System.out.println("Thank you for using the system!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

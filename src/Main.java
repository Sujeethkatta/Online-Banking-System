import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Account Number: ");
                        String accNo = sc.next();
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Initial Balance: ");
                        double bal = sc.nextDouble();
                        bank.createAccount(accNo, name, bal);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();
                        Account acc = bank.findAccount(accNo);
                        if (acc != null) {
                            System.out.print("Enter Amount: ");
                            acc.deposit(sc.nextDouble());
                            bank.saveAccounts();
                            System.out.println("Deposit Successful!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();
                        acc = bank.findAccount(accNo);
                        if (acc != null) {
                            System.out.print("Enter Amount: ");
                            acc.withdraw(sc.nextDouble());
                            bank.saveAccounts();
                            System.out.println("Withdrawal Successful!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.next();
                        acc = bank.findAccount(accNo);
                        if (acc != null) {
                            System.out.println("Balance: " + acc.getBalance());
                        }
                        break;

                    case 5:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
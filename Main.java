
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Balance");
            System.out.println("7. Transfer Money");
            System.out.println("8. Close Account");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.nextLine();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter initial deposit: Rs. ");

                    if (sc.hasNextDouble()) {
                        double initialBalance = sc.nextDouble();
                        sc.nextLine();

                        if (name.isEmpty() || initialBalance < 0) {
                            System.out.println("Invalid name or deposit amount.");
                        } else {
                            bank.createAccount(name, initialBalance);
                        }
                    } else {
                        System.out.println("Invalid amount.");
                        sc.nextLine();
                    }

                    break;

                case 2:

                    bank.viewAccounts();
                    break;

                case 3:

                    System.out.print("Enter account number: ");

                    if (sc.hasNextInt()) {
                        int searchNumber = sc.nextInt();
                        sc.nextLine();
                        bank.searchAccount(searchNumber);
                    } else {
                        System.out.println("Invalid account number.");
                        sc.nextLine();
                    }

                    break;

                case 4:

                    System.out.print("Enter account number: ");

                    if (sc.hasNextInt()) {
                        int depositNumber = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter deposit amount: Rs. ");

                        if (sc.hasNextDouble()) {
                            double amount = sc.nextDouble();
                            sc.nextLine();
                            bank.depositMoney(depositNumber, amount);
                        } else {
                            System.out.println("Invalid amount.");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Invalid account number.");
                        sc.nextLine();
                    }

                    break;

                case 5:

                    System.out.print("Enter account number: ");

                    if (sc.hasNextInt()) {
                        int withdrawNumber = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter withdrawal amount: Rs. ");

                        if (sc.hasNextDouble()) {
                            double amount = sc.nextDouble();
                            sc.nextLine();
                            bank.withdrawMoney(withdrawNumber, amount);
                        } else {
                            System.out.println("Invalid amount.");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Invalid account number.");
                        sc.nextLine();
                    }

                    break;

                case 6:

                    System.out.print("Enter account number: ");

                    if (sc.hasNextInt()) {
                        int balanceNumber = sc.nextInt();
                        sc.nextLine();
                        bank.checkBalance(balanceNumber);
                    } else {
                        System.out.println("Invalid account number.");
                        sc.nextLine();
                    }

                    break;

                case 7:

                    System.out.print("Enter sender account number: ");

                    if (sc.hasNextInt()) {
                        int sender = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter receiver account number: ");

                        if (sc.hasNextInt()) {
                            int receiver = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter transfer amount: Rs. ");

                            if (sc.hasNextDouble()) {
                                double amount = sc.nextDouble();
                                sc.nextLine();

                                bank.transferMoney(sender, receiver, amount);
                            } else {
                                System.out.println("Invalid amount.");
                                sc.nextLine();
                            }
                        } else {
                            System.out.println("Invalid receiver account number.");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Invalid sender account number.");
                        sc.nextLine();
                    }

                    break;

                case 8:

                    System.out.print("Enter account number to close: ");

                    if (sc.hasNextInt()) {
                        int closeNumber = sc.nextInt();
                        sc.nextLine();
                        bank.closeAccount(closeNumber);
                    } else {
                        System.out.println("Invalid account number.");
                        sc.nextLine();
                    }

                    break;

                case 9:

                    System.out.println("Thank you for using the Banking Management System!");
                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}

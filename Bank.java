
import java.util.ArrayList;
import java.io.*;

public class Bank {

    private ArrayList<Account> accounts;
    private int nextAccountNumber;

    private final String DATA_FILE = "data/accounts.txt";

    public Bank() {
        accounts = new ArrayList<>();
        nextAccountNumber = 1001;

        loadAccounts();
    }

    // Create a new account
    public void createAccount(String name, double initialBalance) {

        Account account = new Account(
            nextAccountNumber, name, initialBalance
        );

        accounts.add(account);

        System.out.println("Account created successfully!");
        System.out.println("Account Number: " + nextAccountNumber);

        nextAccountNumber++;

        saveAccounts();
    }

    // Find an account using account number
    private Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    // Display all accounts
    public void viewAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");

        for (Account account : accounts) {
            account.displayAccount();
        }
    }

    // Search an account
    public void searchAccount(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            account.displayAccount();
        }
    }

    // Deposit money
    public void depositMoney(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        }
        else if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        }
        else {
            account.deposit(amount);
            saveAccounts();

            System.out.printf("Rs. %.2f deposited successfully.%n", amount);
            System.out.printf("New Balance: Rs. %.2f%n", account.getBalance());
        }
    }

    // Withdraw money
    public void withdrawMoney(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        }
        else if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        }
        else if (account.withdraw(amount)) {
            saveAccounts();

            System.out.printf("Rs. %.2f withdrawn successfully.%n", amount);
            System.out.printf("Remaining Balance: Rs. %.2f%n",
                    account.getBalance());
        }
        else {
            System.out.println("Insufficient balance.");
        }
    }

    // Check account balance
    public void checkBalance(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.printf("Current Balance: Rs. %.2f%n",
                    account.getBalance());
        }
    }

    // Transfer money
    public void transferMoney(int fromAccount, int toAccount, double amount) {

        Account sender = findAccount(fromAccount);
        Account receiver = findAccount(toAccount);

        if (sender == null || receiver == null) {
            System.out.println("One or both accounts not found.");
        }
        else if (fromAccount == toAccount) {
            System.out.println("Cannot transfer money to the same account.");
        }
        else if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        }
        else if (sender.withdraw(amount)) {
            receiver.deposit(amount);

            saveAccounts();

            System.out.println("Money transferred successfully!");
            System.out.printf("Sender Balance: Rs. %.2f%n",
                    sender.getBalance());
            System.out.printf("Receiver Balance: Rs. %.2f%n",
                    receiver.getBalance());
        }
        else {
            System.out.println("Insufficient balance.");
        }
    }

    // Close an account
    public void closeAccount(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        }
        else if (account.getBalance() > 0) {
            System.out.println("Cannot close an account with remaining balance.");
            System.out.println("Withdraw the balance before closing.");
        }
        else {
            accounts.remove(account);
            saveAccounts();

            System.out.println("Account closed successfully.");
        }
    }

    // Save account information
    private void saveAccounts() {

        try {

            File folder = new File("data");
            folder.mkdirs();

            PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE));

            for (Account account : accounts) {

                writer.println(
                    account.getAccountNumber() + "|" +
                    account.getAccountHolder() + "|" +
                    account.getBalance()
                );
            }

            writer.close();

        }
        catch (IOException e) {
            System.out.println("Error saving account data.");
        }
    }

    // Load previously saved accounts
    private void loadAccounts() {

        File file = new File(DATA_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", 3);

                if (data.length == 3) {

                    int number = Integer.parseInt(data[0]);
                    String name = data[1];
                    double balance = Double.parseDouble(data[2]);

                    Account account = new Account(number, name, balance);

                    accounts.add(account);

                    if (number >= nextAccountNumber) {
                        nextAccountNumber = number + 1;
                    }
                }
            }

        }
        catch (IOException | NumberFormatException e) {
            System.out.println("Error loading account data.");
        }
    }
}

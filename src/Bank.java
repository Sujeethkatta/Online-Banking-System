import java.io.*;
import java.util.*;

public class Bank {
    private List<Account> accounts = new ArrayList<>();
    private final String FILE_NAME = "accounts.txt";

    public Bank() {
        loadAccounts();
    }

    public void createAccount(String accNo, String name, double balance) {
        accounts.add(new Account(accNo, name, balance));
        saveAccounts();
        System.out.println("Account Created Successfully!");
    }

    public Account findAccount(String accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNo))
                return acc;
        }
        return null;
    }

    public void saveAccounts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Account acc : accounts) {
                writer.write(acc.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts.");
        }
    }

    public void loadAccounts() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                accounts.add(new Account(data[0], data[1], Double.parseDouble(data[2])));
            }
        } catch (IOException e) {
            // File may not exist first time
        }
    }
}
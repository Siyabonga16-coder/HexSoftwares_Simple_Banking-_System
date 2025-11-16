import javax.swing.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Scanner;

public class BankSystem {
    private Map<String, Customer> customers;
    private static final String FILE_NAME = "CustomerDetails.json";

    public BankSystem() {
        this.customers = new HashMap<>();
    }

    public void LoadCustomers() {
        try (Reader reader = new FileReader(FILE_NAME)) {
            Gson gson = new Gson();
            java.lang.reflect.Type mapType = new TypeToken<Map<String, Customer>>(){}.getType();
            Map<String, Customer> loaded = gson.fromJson(reader, mapType);
            customers = (loaded != null) ? loaded : new HashMap<>();
        } catch (IOException e) {
            customers = new HashMap<>();
        }
    }

    public void SaveCustomers() {
        try (Writer writer = new FileWriter(FILE_NAME)) {
            Gson gson = new Gson();
            gson.toJson(customers, writer);
            writer.flush(); // ensure data is written
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createCustomer(String name, String id, String pin) {
        if (!Customer.isValidId(id)) {
            System.out.println("Invalid ID. Must be 13 digits.");
            return;
        }
        if (!customers.containsKey(id)) {
            Customer customer = new Customer(name, id, pin);
            customers.put(id, customer);
            SaveCustomers();
            System.out.println("Customer created successfully.");
        } else {
            System.out.println("Customer with this ID already exists.");
        }
    }

    public void createAccount(String customerId, String accountNumber, String accountType) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            if (customer.getAccountByNumber(accountNumber) == null) {
                BankAccount account = new BankAccount(accountNumber, accountType);
                customer.addAccount(account);
                SaveCustomers();
                System.out.println("Account created successfully.");
            } else {
                System.out.println("Account number already exists for this customer.");
            }
        } else {
            System.out.println("Customer not found.");
        }
    }

    public void deposit(String customerId, String accountNumber, double amount, String inputPin) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            if (!customer.validatePin(inputPin)) {
                System.out.println("Invalid PIN. Deposit denied.");
                return;
            }
            BankAccount account = customer.getAccountByNumber(accountNumber);
            if (account != null) {
                account.deposit(amount);
                SaveCustomers();
                System.out.println("Deposit successful.");
            } else {
                System.out.println("Account not found.");
            }
        } else {
            System.out.println("Customer not found.");
        }
    }

    public void withdraw(String customerId, String accountNumber, double amount, String inputPin) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            if (!customer.validatePin(inputPin)) {
                System.out.println("Invalid PIN. Withdrawal denied.");
                return;
            }
            BankAccount account = customer.getAccountByNumber(accountNumber);
            if (account != null) {
                account.withdraw(amount);
                SaveCustomers();
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Account not found.");
            }
        } else {
            System.out.println("Customer not found.");
        }
    }

    public double checkBalance(String customerId, String accountNumber, String inputPin) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            if (!customer.validatePin(inputPin)) {
                System.out.println("Invalid PIN. Access denied.");
                return -1.0;
            }
            BankAccount account = customer.getAccountByNumber(accountNumber);
            if (account != null) {
                return account.getBalance();
            }
        }
        System.out.println("Customer or account not found.");
        return -1.0;
    }

    public boolean isValidCustomer(String customerId) {
        return customers.containsKey(customerId);
    }

    public boolean haveAccount(String customerId, String accountNumber) {
        Customer customer = customers.get(customerId);
        return customer != null && customer.getAccountByNumber(accountNumber) != null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankSystemUI());
    }
}


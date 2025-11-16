import java.util.ArrayList;
import java.util.List;

public class Customer {
    // Attributes
    private String name;
    private String id;
    private String pin;
    private List<BankAccount> accounts;

    // Constructor
    public Customer(String name, String id, String pin) {
        if (!isValidId(id)) {
            throw new IllegalArgumentException("Customer ID must be exactly 13 digits.");
        }
        this.name = name;
        this.id = id;
        this.pin = pin;
        this.accounts = new ArrayList<>();
    }

    // ID validation method
    public static boolean isValidId(String id) {
        return id != null && id.matches("\\d{13}");
    }

    // PIN validation method
    public boolean validatePin(String inputPin) {
        return this.pin != null && this.pin.equals(inputPin.trim());
    }

    // Account management
    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    public BankAccount getAccountByNumber(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return String.format("Customer %s (ID: %s) Accounts: %d", name, id, accounts.size());
    }
}

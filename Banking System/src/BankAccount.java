public class BankAccount {
    private String accountNumber;
    private double balance;
    private String accountType;

    public BankAccount(String accountNumber, String accountType) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = 0.0;
    }


    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
        System.out.println("Successfully deposited " + amount + " into account " + accountNumber);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            this.balance -= amount;
            System.out.println("Successfully withdrawn " + amount + " from account " + accountNumber);
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    @Override
    public String toString() {
        return String.format("Account %s (%s) Balance: %.2f", accountNumber, accountType, balance);
    }
}



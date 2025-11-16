import javax.swing.*;
import java.awt.*;

public class BankSystemUI extends JFrame {
    private BankSystem bankSystem;
    private JPanel mainPanel;
    private JButton createCustomerBtn, createAccountBtn, depositBtn, withdrawBtn, checkBalanceBtn;

    public BankSystemUI() {
        bankSystem = new BankSystem();
        bankSystem.LoadCustomers(); // load JSON data at startup

        this.setTitle("Capitec Bank System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(450, 450);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.add(createPanel(), BorderLayout.CENTER);
        this.setVisible(true);
    }

    public JPanel createPanel() {
        JPanel fullPanel = new JPanel(new BorderLayout(20, 20));
        fullPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        JPanel leftPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        leftPanel.setPreferredSize(new Dimension(180, 200));

        createCustomerBtn = new JButton("Create Customer");
        createCustomerBtn.setFont(buttonFont);

        depositBtn = new JButton("Deposit");
        depositBtn.setFont(buttonFont);

        checkBalanceBtn = new JButton("Check Balance");
        checkBalanceBtn.setFont(buttonFont);

        leftPanel.add(createCustomerBtn);
        leftPanel.add(depositBtn);
        leftPanel.add(checkBalanceBtn);

        JPanel rightPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        rightPanel.setPreferredSize(new Dimension(180, 200));

        createAccountBtn = new JButton("Create Account");
        createAccountBtn.setFont(buttonFont);

        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setFont(buttonFont);

        JButton backBtn = new JButton("Cancel");
        backBtn.setFont(buttonFont);

        rightPanel.add(createAccountBtn);
        rightPanel.add(withdrawBtn);
        rightPanel.add(backBtn);


        JLabel welcomeLabel = new JLabel("<html><div style='text-align:center;'>Welcome to Capitec Bank System<br>Select an option</div></html>", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));

        fullPanel.add(leftPanel, BorderLayout.WEST);
        fullPanel.add(welcomeLabel, BorderLayout.CENTER);
        fullPanel.add(rightPanel, BorderLayout.EAST);


        backBtn.addActionListener(e -> dispose());
        createCustomerBtn.addActionListener(e -> showCreateCustomer());
        createAccountBtn.addActionListener(e -> showCreateAccountForm());
        depositBtn.addActionListener(e -> showDepositForm());
        withdrawBtn.addActionListener(e -> showWithdrawForm());
        checkBalanceBtn.addActionListener(e -> showCheckBalanceForm());

        return fullPanel;
    }





    private void styleField(JTextField field, String tooltip) {
        field.setPreferredSize(new Dimension(250, 35));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setToolTipText(tooltip);
    }

    private void showCreateCustomer() {
        JTextField nameField = new JTextField();
        styleField(nameField, "Enter full name");

        JTextField idField = new JTextField();
        styleField(idField, "Enter 13-digit ID number");

        JPasswordField pinField = new JPasswordField();
        styleField(pinField, "Enter a 4-digit PIN");

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.add(new JLabel("Customer Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Customer ID (13 digits):"));
        panel.add(idField);
        panel.add(new JLabel("PIN:"));
        panel.add(pinField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Create Customer", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            if (!idField.getText().trim().matches("\\d{13}")) {
                JOptionPane.showMessageDialog(this, "ID must be exactly 13 digits.");
                return;
            }
            bankSystem.createCustomer(nameField.getText().trim(), idField.getText().trim(), new String(pinField.getPassword()));
            JOptionPane.showMessageDialog(this, "Customer created successfully!");
        }
    }


    private void showCreateAccountForm() {
        JTextField customerIdField = new JTextField();
        styleField(customerIdField, "Enter existing customer ID");

        JTextField accountNumberField = new JTextField();
        styleField(accountNumberField, "Choose a unique account number");

        JComboBox<String> accountTypeBox = new JComboBox<>(new String[]{"Savings", "Checking"});
        accountTypeBox.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.add(new JLabel("Customer ID (13 digits):"));
        panel.add(customerIdField);
        panel.add(new JLabel("Account Number:"));
        panel.add(accountNumberField);
        panel.add(new JLabel("Account Type:"));
        panel.add(accountTypeBox);

        int result = JOptionPane.showConfirmDialog(this, panel, "Create Account", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String customerId = customerIdField.getText().trim();
            String accountNumber = accountNumberField.getText().trim();
            String accountType = accountTypeBox.getSelectedItem().toString();

            if (!bankSystem.isValidCustomer(customerId)) {
                JOptionPane.showMessageDialog(this, "Customer not found. Please create the customer first.");
                return;
            }

            bankSystem.createAccount(customerId, accountNumber, accountType);
            bankSystem.SaveCustomers();
            JOptionPane.showMessageDialog(this, "Account created successfully!");
        }
    }

    private void showDepositForm() {
        JTextField customerIdField = new JTextField();
        styleField(customerIdField, "Enter customer ID");

        JTextField accountNumberField = new JTextField();
        styleField(accountNumberField, "Enter account number");

        JTextField amountField = new JTextField();
        styleField(amountField, "Enter deposit amount");

        JPasswordField pinField = new JPasswordField();
        styleField(pinField, "Enter PIN");

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.add(new JLabel("Customer ID:"));
        panel.add(customerIdField);
        panel.add(new JLabel("Account Number:"));
        panel.add(accountNumberField);
        panel.add(new JLabel("Amount to Deposit:"));
        panel.add(amountField);
        panel.add(new JLabel("PIN:"));
        panel.add(pinField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Deposit Money", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                bankSystem.deposit(customerIdField.getText().trim(), accountNumberField.getText().trim(), amount, new String(pinField.getPassword()));
                JOptionPane.showMessageDialog(this, "Deposit successful!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for amount.");
            }
        }
    }

    private void showWithdrawForm() {
        JTextField customerIdField = new JTextField();
        styleField(customerIdField, "Enter customer ID");

        JTextField accountNumberField = new JTextField();
        styleField(accountNumberField, "Enter account number");

        JTextField amountField = new JTextField();
        styleField(amountField, "Enter withdrawal amount");

        JPasswordField pinField = new JPasswordField();
        styleField(pinField, "Enter PIN");

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.add(new JLabel("Customer ID:"));
        panel.add(customerIdField);
        panel.add(new JLabel("Account Number:"));
        panel.add(accountNumberField);
        panel.add(new JLabel("Amount to Withdraw:"));
        panel.add(amountField);
        panel.add(new JLabel("PIN:"));
        panel.add(pinField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Withdraw Money", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                bankSystem.withdraw(customerIdField.getText().trim(), accountNumberField.getText().trim(), amount, new String(pinField.getPassword()));
                JOptionPane.showMessageDialog(this, "Withdrawal successful!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for amount.");
            }
        }
    }

    private void showCheckBalanceForm() {
        JTextField customerIdField = new JTextField();
        styleField(customerIdField, "Enter customer ID");

        JTextField accountNumberField = new JTextField();
        styleField(accountNumberField, "Enter account number");

        JPasswordField pinField = new JPasswordField();
        styleField(pinField, "Enter PIN");

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.add(new JLabel("Customer ID:"));
        panel.add(customerIdField);
        panel.add(new JLabel("Account Number:"));
        panel.add(accountNumberField);
        panel.add(new JLabel("PIN:"));
        panel.add(pinField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Check Balance", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            double balance = bankSystem.checkBalance(customerIdField.getText().trim(), accountNumberField.getText().trim(), new String(pinField.getPassword()));
            if (balance >= 0) {
                JOptionPane.showMessageDialog(this, "Balance: " + balance);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials or account not found.");
            }
        }
    }
}

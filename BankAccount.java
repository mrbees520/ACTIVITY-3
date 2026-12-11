public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        accountNumber = "None";
        accountHolder = "None";
        accountType = "Savings";
        balance = 0;
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double balance) {
        this.accountNumber = "None";
        this.accountHolder = "None";
        this.accountType = accountType;
        this.balance = 0;

        if (accountNumber.isEmpty()) {
            System.out.println("Account number cannot be empty.");
        } else {
            this.accountNumber = accountNumber;
        }

        if (accountHolder.isEmpty()) {
            System.out.println("Account holder cannot be empty.");
        } else {
            this.accountHolder = accountHolder;
        }

        if (balance < 0) {
            System.out.println("Initial balance cannot be negative.");
        } else {
            this.balance = balance;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder.isEmpty()) {
            System.out.println("Account holder cannot be empty.");
        } else {
            this.accountHolder = accountHolder;
        }
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
        } else {
            balance = balance + amount;
            System.out.println("Deposited " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (amount > balance) {
            System.out.println("Not enough money.");
        } else {
            balance = balance - amount;
            System.out.println("Withdrew " + amount);
        }
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}


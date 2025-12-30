public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance >= 0 ? initialBalance : 0;
        this.accountType = accountType;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    // Deposit method
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited Rs." + amount + " to account " + accountNumber);
            System.out.println("New balance: Rs." + balance);
            return true;
        } else {
            System.out.println("Invalid deposit amount. Amount must be greater than 0.");
            return false;
        }
    }

    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Amount must be greater than 0.");
            return false;
        }
        
        if (amount > balance) {
            System.out.println("Insufficient balance. Current balance: Rs." + balance + ", Withdrawal amount: Rs." + amount);
            return false;
        }
        
        balance -= amount;
        System.out.println("Successfully withdrew Rs." + amount + " from account " + accountNumber);
        System.out.println("New balance: Rs." + balance);
        return true;
    }

    // Check balance method
    public void checkBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: Rs." + balance);
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
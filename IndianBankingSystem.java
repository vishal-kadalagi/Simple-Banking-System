import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IndianBankingSystem {
    private List<Customer> customers;
    private List<BankAccount> accounts;
    private Scanner scanner;

    public IndianBankingSystem() {
        this.customers = new ArrayList<>();
        this.accounts = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // Method to generate Indian-style account number
    public String generateAccountNumber() {
        // Generate a random 12-digit account number in Indian banking format
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            sb.append((int)(Math.random() * 10));
        }
        return sb.toString();
    }

    // Method to create a new customer
    public Customer createCustomer(String name, String address, String phoneNumber, String email) {
        String customerId = "CUST" + String.format("%06d", customers.size() + 1);
        Customer customer = new Customer(customerId, name, address, phoneNumber, email);
        customers.add(customer);
        System.out.println("Customer created successfully with ID: " + customerId);
        return customer;
    }

    // Method to create a new account for a customer
    public BankAccount createAccount(String customerName, String accountType, double initialBalance) {
        // Find customer by name
        Customer customer = null;
        for (Customer cust : customers) {
            if (cust.getName().equalsIgnoreCase(customerName)) {
                customer = cust;
                break;
            }
        }

        if (customer == null) {
            System.out.println("Customer with name " + customerName + " not found.");
            return null;
        }

        String accountNumber = generateAccountNumber();
        BankAccount account = new BankAccount(accountNumber, customerName, initialBalance, accountType);
        accounts.add(account);
        
        // Add account to customer
        customer.addAccount(account);
        
        System.out.println("Account created successfully with number: " + accountNumber);
        System.out.println("Account Holder: " + customerName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Initial Balance: Rs." + initialBalance);
        
        return account;
    }

    // Method to find an account by account number
    public BankAccount findAccount(String accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    // Method to display Indian banking information
    public void displayIndianBankingInfo() {
        System.out.println("\n=== Indian Banking System ===");
        System.out.println("Reserve Bank of India (RBI) Compliant");
        System.out.println("Indian Rupee (Rs.) Currency");
        System.out.println("IFSC Code: HDFC0000123 (Sample)");
        System.out.println("MICR Code: 400249002 (Sample)");
        System.out.println("GST Registration: 27AABCU9603RZES");
        System.out.println("Banking Hours: 9:00 AM to 4:00 PM (Mon-Fri)");
        System.out.println("Customer Care: 1800-1080 (Toll Free)");
        System.out.println("================================================\n");
    }

    // Interactive menu system
    public void start() {
        displayIndianBankingInfo();
        
        while (true) {
            System.out.println("\n=== Indian Banking System ===");
            System.out.println("1. Create New Customer");
            System.out.println("2. Create New Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Display Customer Info");
            System.out.println("7. List All Accounts");
            System.out.println("8. Exit");
            System.out.print("Choose an option (1-8): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    createNewCustomer();
                    break;
                case 2:
                    createNewAccount();
                    break;
                case 3:
                    performDeposit();
                    break;
                case 4:
                    performWithdrawal();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    displayCustomerInfo();
                    break;
                case 7:
                    listAllAccounts();
                    break;
                case 8:
                    System.out.println("Thank you for using Indian Banking System. Have a great day!");
                    return;
                default:
                    System.out.println("Invalid option. Please choose between 1-8.");
            }
        }
    }

    private void createNewCustomer() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        createCustomer(name, address, phone, email);
    }

    private void createNewAccount() {
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        System.out.print("Enter account type (Savings/Current): ");
        String accountType = scanner.nextLine();
        System.out.print("Enter initial deposit amount: Rs.");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        createAccount(customerName, accountType, initialBalance);
    }

    private void performDeposit() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        BankAccount account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found with number: " + accountNumber);
            return;
        }
        
        System.out.print("Enter deposit amount: Rs.");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        account.deposit(amount);
    }

    private void performWithdrawal() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        BankAccount account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found with number: " + accountNumber);
            return;
        }
        
        System.out.print("Enter withdrawal amount: Rs.");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        account.withdraw(amount);
    }

    private void checkBalance() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        BankAccount account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found with number: " + accountNumber);
            return;
        }
        
        account.checkBalance();
    }

    private void displayCustomerInfo() {
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        
        Customer customer = null;
        for (Customer cust : customers) {
            if (cust.getName().equalsIgnoreCase(customerName)) {
                customer = cust;
                break;
            }
        }
        
        if (customer == null) {
            System.out.println("Customer with name " + customerName + " not found.");
            return;
        }
        
        customer.displayCustomerInfo();
    }

    private void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found in the system.");
            return;
        }
        
        System.out.println("\n=== All Accounts in System ===");
        for (int i = 0; i < accounts.size(); i++) {
            BankAccount account = accounts.get(i);
            System.out.println((i + 1) + ". Account Number: " + account.getAccountNumber() + 
                             ", Holder: " + account.getAccountHolderName() + 
                             ", Type: " + account.getAccountType() + 
                             ", Balance: Rs." + account.getBalance());
        }
    }

    public static void main(String[] args) {
        IndianBankingSystem bankingSystem = new IndianBankingSystem();
        bankingSystem.start();
    }
}
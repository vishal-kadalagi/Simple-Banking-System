import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String name;
    private String address;
    private String phoneNumber;
    private String email;
    private List<BankAccount> accounts;

    // Constructor
    public Customer(String customerId, String name, String address, String phoneNumber, String email) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.accounts = new ArrayList<>();
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public List<BankAccount> getAccounts() {
        return new ArrayList<>(accounts); // Return a copy to maintain encapsulation
    }

    // Setters
    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Add account to customer
    public boolean addAccount(BankAccount account) {
        // Check if account already exists
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(account.getAccountNumber())) {
                System.out.println("Account with number " + account.getAccountNumber() + " already exists for this customer.");
                return false;
            }
        }
        
        accounts.add(account);
        System.out.println("Account " + account.getAccountNumber() + " added to customer " + name);
        return true;
    }

    // Remove account from customer
    public boolean removeAccount(String accountNumber) {
        boolean removed = accounts.removeIf(account -> account.getAccountNumber().equals(accountNumber));
        if (removed) {
            System.out.println("Account " + accountNumber + " removed from customer " + name);
        } else {
            System.out.println("Account " + accountNumber + " not found for customer " + name);
        }
        return removed;
    }

    // Get account by account number
    public BankAccount getAccount(String accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    // Display customer information
    public void displayCustomerInfo() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Number of Accounts: " + accounts.size());
        
        if (!accounts.isEmpty()) {
            System.out.println("Accounts:");
            for (int i = 0; i < accounts.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + accounts.get(i).getAccountNumber() + 
                                 " (" + accounts.get(i).getAccountType() + ")");
            }
        }
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", numberOfAccounts=" + accounts.size() +
                '}';
    }
}
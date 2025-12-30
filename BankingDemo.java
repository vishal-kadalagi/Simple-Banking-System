public class BankingDemo {
    public static void main(String[] args) {
        System.out.println("=== Simple Banking System Demo ===\n");
        
        // Create a banking system instance
        IndianBankingSystem bankingSystem = new IndianBankingSystem();
        
        // Create a customer
        System.out.println("Creating customer...");
        Customer customer1 = bankingSystem.createCustomer(
            "Rahul Sharma", 
            "Mumbai, Maharashtra", 
            "9876543210", 
            "rahul.sharma@email.com"
        );
        
        System.out.println("\nCreating accounts for customer...");
        // Create accounts for the customer
        BankAccount savingsAccount = bankingSystem.createAccount(
            "Rahul Sharma", 
            "Savings", 
            5000.0
        );
        
        BankAccount currentAccount = bankingSystem.createAccount(
            "Rahul Sharma", 
            "Current", 
            10000.0
        );
        
        System.out.println("\n--- Testing Operations ---");
        
        // Test deposit
        System.out.println("\nDepositing Rs.2000 to savings account:");
        if (savingsAccount != null) {
            savingsAccount.deposit(2000.0);
        }
        
        // Test withdrawal
        System.out.println("\nWithdrawing Rs.1500 from savings account:");
        if (savingsAccount != null) {
            savingsAccount.withdraw(1500.0);
        }
        
        // Test insufficient balance withdrawal
        System.out.println("\nAttempting to withdraw Rs.10000 from savings account (should fail):");
        if (savingsAccount != null) {
            savingsAccount.withdraw(10000.0);
        }
        
        // Check balance
        System.out.println("\nChecking savings account balance:");
        if (savingsAccount != null) {
            savingsAccount.checkBalance();
        }
        
        // Display customer info
        System.out.println("\nDisplaying customer information:");
        if (customer1 != null) {
            customer1.displayCustomerInfo();
        }
        
        System.out.println("\nDemo completed successfully!");
    }
}
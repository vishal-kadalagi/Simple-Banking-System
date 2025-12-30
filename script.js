// Banking System Frontend
class BankingSystem {
    constructor() {
        this.accounts = [];
        this.customers = [];
        this.transactions = [];
        this.nextAccountId = 1;
        this.nextCustomerId = 1;
        this.init();
    }

    init() {
        this.bindEvents();
        this.loadSampleData();
        this.displayTransactionHistory();
    }

    bindEvents() {
        // Form submissions
        document.getElementById('createAccountForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.createAccount();
        });

        document.getElementById('balanceForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.checkBalance();
        });

        document.getElementById('transactionForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.processTransaction();
        });

        document.getElementById('addCustomerForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.addCustomer();
        });

        // Navigation
        document.querySelectorAll('nav a').forEach(link => {
            link.addEventListener('click', (e) => {
                e.preventDefault();
                const targetId = e.target.getAttribute('href').substring(1);
                scrollToSection(targetId);
            });
        });
    }

    loadSampleData() {
        // Add sample customer
        this.customers.push({
            id: this.nextCustomerId++,
            name: 'Rahul Sharma',
            address: 'Mumbai, Maharashtra',
            phone: '9876543210',
            email: 'rahul.sharma@email.com',
            accounts: ['ACC001', 'ACC002']
        });

        // Add sample accounts
        this.accounts.push({
            number: 'ACC001',
            holder: 'Rahul Sharma',
            type: 'Savings',
            balance: 5000.00,
            customerId: 1
        });

        this.accounts.push({
            number: 'ACC002',
            holder: 'Rahul Sharma',
            type: 'Current',
            balance: 10000.00,
            customerId: 1
        });

        // Add sample transactions
        this.transactions.push({
            id: 1,
            accountNumber: 'ACC001',
            type: 'deposit',
            amount: 5000.00,
            balanceAfter: 5000.00,
            timestamp: new Date().toLocaleString()
        });
        
        this.transactions.push({
            id: 2,
            accountNumber: 'ACC002',
            type: 'deposit',
            amount: 10000.00,
            balanceAfter: 10000.00,
            timestamp: new Date(Date.now() - 3600000).toLocaleString()
        });

        this.displayCustomers();
        this.displayTransactionHistory();
    }

    createAccount() {
        const customerName = document.getElementById('customerName').value;
        const accountType = document.getElementById('accountType').value;
        const initialBalance = parseFloat(document.getElementById('initialBalance').value);

        // Validate inputs
        if (!customerName || !accountType || initialBalance === null || isNaN(initialBalance)) {
            this.showMessage('Please fill all fields correctly!', 'error');
            return;
        }

        // Check if customer exists
        const customer = this.customers.find(c => c.name.toLowerCase() === customerName.toLowerCase());
        if (!customer) {
            this.showMessage('Customer not found. Please add the customer first.', 'error');
            return;
        }

        const account = {
            number: 'ACC' + String(this.nextAccountId++).padStart(3, '0'),
            holder: customerName,
            type: accountType,
            balance: initialBalance,
            customerId: customer.id
        };

        this.accounts.push(account);
        customer.accounts.push(account.number);
        
        this.showMessage(`Account ${account.number} created successfully for ${customerName} with initial balance of Rs.${initialBalance.toFixed(2)}!`, 'success');
        
        // Reset form
        document.getElementById('createAccountForm').reset();
        
        // Close modal
        closeModal('createAccountModal');
    }

    checkBalance() {
        const accountNumber = document.getElementById('accountNumber').value;
        
        if (!accountNumber) {
            this.showMessage('Please enter an account number!', 'error');
            return;
        }
        
        const account = this.accounts.find(acc => acc.number === accountNumber);
        
        if (account) {
            const resultDiv = document.getElementById('balanceResult');
            resultDiv.innerHTML = `
                <h4>Account Details</h4>
                <p><strong>Account Number:</strong> ${account.number}</p>
                <p><strong>Account Holder:</strong> ${account.holder}</p>
                <p><strong>Account Type:</strong> ${account.type}</p>
                <p><strong>Current Balance:</strong> Rs.${account.balance.toFixed(2)}</p>
            `;
            this.showMessage('Balance retrieved successfully!', 'success');
        } else {
            this.showMessage('Account not found!', 'error');
        }
    }

    processTransaction() {
        const accountNumber = document.getElementById('transAccountNumber').value;
        const transactionType = document.getElementById('transactionType').value;
        const amount = parseFloat(document.getElementById('transactionAmount').value);

        // Validate inputs
        if (!accountNumber || !transactionType || amount === null || isNaN(amount) || amount <= 0) {
            this.showMessage('Please fill all fields correctly!', 'error');
            return;
        }

        const account = this.accounts.find(acc => acc.number === accountNumber);
        
        if (!account) {
            this.showMessage('Account not found!', 'error');
            return;
        }

        if (transactionType === 'withdraw' && amount > account.balance) {
            this.showMessage('Insufficient balance!', 'error');
            return;
        }

        const oldBalance = account.balance;
        if (transactionType === 'deposit') {
            account.balance += amount;
        } else if (transactionType === 'withdraw') {
            account.balance -= amount;
        }

        // Add transaction record
        const transaction = {
            id: this.transactions.length + 1,
            accountNumber: accountNumber,
            type: transactionType,
            amount: amount,
            balanceAfter: account.balance,
            timestamp: new Date().toLocaleString()
        };

        this.transactions.push(transaction);

        // Update transaction history display
        this.displayTransactionHistory();
        
        this.showMessage(`Transaction successful! New balance: Rs.${account.balance.toFixed(2)}`, 'success');
        
        // Reset form
        document.getElementById('transactionForm').reset();
        
        // Close modal
        closeModal('transactionModal');
    }

    addCustomer() {
        const name = document.getElementById('custName').value;
        const address = document.getElementById('custAddress').value;
        const phone = document.getElementById('custPhone').value;
        const email = document.getElementById('custEmail').value;

        // Validate inputs
        if (!name || !address || !phone || !email) {
            this.showMessage('Please fill all fields!', 'error');
            return;
        }

        // Check if customer already exists
        const existingCustomer = this.customers.find(c => c.name.toLowerCase() === name.toLowerCase());
        if (existingCustomer) {
            this.showMessage('Customer with this name already exists!', 'error');
            return;
        }

        const customer = {
            id: this.nextCustomerId++,
            name: name,
            address: address,
            phone: phone,
            email: email,
            accounts: []
        };

        this.customers.push(customer);
        
        this.showMessage(`Customer ${name} added successfully!`, 'success');
        
        // Reset form
        document.getElementById('addCustomerForm').reset();
        
        // Close modal
        closeModal('addCustomerModal');
        
        // Update customer list
        this.displayCustomers();
    }

    displayCustomers() {
        const customerList = document.getElementById('customerList');
        if (this.customers.length === 0) {
            customerList.innerHTML = '<p class="no-customers">No customers found</p>';
            return;
        }

        let html = '';
        this.customers.forEach(customer => {
            html += `
                <div class="customer-item">
                    <h4>${customer.name}</h4>
                    <p><strong>Address:</strong> ${customer.address}</p>
                    <p><strong>Phone:</strong> ${customer.phone}</p>
                    <p><strong>Email:</strong> ${customer.email}</p>
                    <p><strong>Accounts:</strong> ${customer.accounts.length}</p>
                    <p><strong>Account Numbers:</strong> ${customer.accounts.join(', ') || 'None'}</p>
                </div>
            `;
        });

        customerList.innerHTML = html;
    }

    displayTransactionHistory() {
        const transactionList = document.getElementById('transactionList');
        
        if (this.transactions.length === 0) {
            transactionList.innerHTML = `
                <div class="no-transactions">
                    <i class="fas fa-history"></i>
                    <p>No transactions yet</p>
                </div>
            `;
            return;
        }

        // Sort transactions by timestamp (newest first)
        const sortedTransactions = [...this.transactions].sort((a, b) => 
            new Date(b.timestamp) - new Date(a.timestamp)
        );

        let html = '';
        sortedTransactions.forEach(transaction => {
            const typeClass = transaction.type === 'deposit' ? 'deposit' : 'withdraw';
            const typeText = transaction.type === 'deposit' ? 'Deposit' : 'Withdrawal';
            const icon = transaction.type === 'deposit' ? 'fa-arrow-down' : 'fa-arrow-up';
            
            html += `
                <div class="transaction-item ${typeClass}">
                    <div class="transaction-info">
                        <p><strong>${typeText}</strong></p>
                        <p><strong>Account:</strong> ${transaction.accountNumber}</p>
                        <p><strong>Date:</strong> ${transaction.timestamp}</p>
                    </div>
                    <div class="amount">
                        <i class="fas ${icon}"></i>
                        <span>Rs.${transaction.amount.toFixed(2)}</span>
                    </div>
                </div>
            `;
        });

        transactionList.innerHTML = html;
    }

    showMessage(message, type) {
        // Create message element
        const messageEl = document.createElement('div');
        messageEl.className = `message message-${type}`;
        messageEl.textContent = message;
        messageEl.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            padding: 1rem 2rem;
            background: ${type === 'success' ? '#4CAF50' : '#f44336'};
            color: white;
            border-radius: 5px;
            z-index: 3000;
            box-shadow: 0 4px 12px rgba(0,0,0,0.3);
            animation: slideIn 0.3s ease;
        `;

        document.body.appendChild(messageEl);

        // Remove message after 3 seconds
        setTimeout(() => {
            messageEl.remove();
        }, 3000);
    }
}

// Modal functions
function openModal(modalId) {
    document.getElementById(modalId).style.display = 'block';
    
    // If opening view accounts modal, populate the account list
    if (modalId === 'viewAccountsModal') {
        displayAllAccounts();
    }
}

function closeModal(modalId) {
    document.getElementById(modalId).style.display = 'none';
    // Clear any results when closing balance modal
    if (modalId === 'balanceModal') {
        document.getElementById('balanceResult').innerHTML = '';
    }
    // Clear account list when closing view accounts modal
    if (modalId === 'viewAccountsModal') {
        document.getElementById('accountList').innerHTML = '';
    }
}

// Close modal when clicking outside
window.onclick = function(event) {
    const modals = document.querySelectorAll('.modal');
    modals.forEach(modal => {
        if (event.target === modal) {
            modal.style.display = 'none';
            // Clear any results when closing balance modal
            if (modal.id === 'balanceModal') {
                document.getElementById('balanceResult').innerHTML = '';
            }
            // Close account list when clicking outside
            if (modal.id === 'viewAccountsModal') {
                document.getElementById('accountList').innerHTML = '';
            }
        }
    });
}

// Add function to display all accounts
function displayAllAccounts() {
    const accountList = document.getElementById('accountList');
    const accounts = window.bankingSystem.accounts;
    
    if (accounts.length === 0) {
        accountList.innerHTML = '<p class="no-accounts">No accounts found</p>';
        return;
    }

    let html = '';
    accounts.forEach(account => {
        html += `
            <div class="account-item">
                <h4>Account Number: ${account.number}</h4>
                <p><strong>Account Holder:</strong> ${account.holder}</p>
                <p><strong>Account Type:</strong> ${account.type}</p>
                <p><strong>Balance:</strong> Rs.${account.balance.toFixed(2)}</p>
                <p><strong>Customer ID:</strong> ${account.customerId}</p>
            </div>
        `;
    });

    accountList.innerHTML = html;
}

// Scroll to section
function scrollToSection(sectionId) {
    const element = document.getElementById(sectionId);
    if (element) {
        element.scrollIntoView({ behavior: 'smooth' });
    }
}

// Initialize banking system when page loads
document.addEventListener('DOMContentLoaded', () => {
    const bankingSystem = new BankingSystem();
    window.bankingSystem = bankingSystem; // Make it globally accessible for debugging
});

// Add CSS for messages
const style = document.createElement('style');
style.textContent = `
    @keyframes slideIn {
        from {
            transform: translateX(100%);
            opacity: 0;
        }
        to {
            transform: translateX(0);
            opacity: 1;
        }
    }
`;
document.head.appendChild(style);
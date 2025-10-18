import java.util.HashMap;
import java.util.ArrayList;

/**
 * Bank class with transfer and admin functionality
 */
public class Bank {
    private HashMap<String, Customer> customers;
    private HashMap<String, BankAccount> accounts;
    private static int nextAccountNumber = 1001;
    
    public Bank() {
        customers = new HashMap<>();
        accounts = new HashMap<>();
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // Create sample customers
        Customer customer1 = new Customer("SA001", "Syed Amaan Ali", "1234");
        Customer customer2 = new Customer("SA002", "Syed Amaan Ali", "5678");
        Customer customer3 = new Customer("SA003", "Syed Amaan Ali", "9999");
        
        // Create accounts
        SavingsAccount savings1 = new SavingsAccount("SAV001", 2000.0, "SA001");
        CheckingAccount checking1 = new CheckingAccount("CHK001", 1500.0, "SA001");
        SavingsAccount savings2 = new SavingsAccount("SAV002", 3000.0, "SA002");
        CheckingAccount checking2 = new CheckingAccount("CHK002", 800.0, "SA002");
        SavingsAccount savings3 = new SavingsAccount("SAV003", 5000.0, "SA003");
        
        // Add accounts to customers
        customer1.addAccount(savings1);
        customer1.addAccount(checking1);
        customer2.addAccount(savings2);
        customer2.addAccount(checking2);
        customer3.addAccount(savings3);
        
        // Store in HashMaps
        customers.put("SA001", customer1);
        customers.put("SA002", customer2);
        customers.put("SA003", customer3);
        
        accounts.put("SAV001", savings1);
        accounts.put("CHK001", checking1);
        accounts.put("SAV002", savings2);
        accounts.put("CHK002", checking2);
        accounts.put("SAV003", savings3);
    }
    
    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }
    
    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    public ArrayList<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
    
    public ArrayList<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }
    
    // Transfer functionality
    public boolean transferFunds(String fromAccountNumber, String toAccountNumber, double amount) {
        BankAccount fromAccount = accounts.get(fromAccountNumber);
        BankAccount toAccount = accounts.get(toAccountNumber);
        
        if (fromAccount == null || toAccount == null) {
            return false;
        }
        
        if (!fromAccount.isActive() || !toAccount.isActive()) {
            return false;
        }
        
        // Attempt withdrawal from source account
        if (fromAccount.withdraw(amount)) {
            // Remove the last withdrawal transaction and add transfer out
            fromAccount.getTransactionHistory().remove(fromAccount.getTransactionHistory().size() - 1);
            fromAccount.addTransferTransaction(Transaction.TransactionType.TRANSFER_OUT, amount, toAccountNumber, Transaction.TransactionStatus.SUCCESS);
            
            // Deposit to destination account
            toAccount.deposit(amount);
            // Remove the last deposit transaction and add transfer in
            toAccount.getTransactionHistory().remove(toAccount.getTransactionHistory().size() - 1);
            toAccount.addTransferTransaction(Transaction.TransactionType.TRANSFER_IN, amount, fromAccountNumber, Transaction.TransactionStatus.SUCCESS);
            
            return true;
        }
        
        return false;
    }
    
    // Admin functionality
    public String createNewAccount(String customerId, String accountType, double initialBalance) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            return null;
        }
        
        String accountNumber;
        BankAccount newAccount;
        
        if (accountType.equalsIgnoreCase("savings")) {
            accountNumber = "SA" + String.format("%03d", nextAccountNumber++);
            newAccount = new SavingsAccount(accountNumber, initialBalance, customerId);
        } else if (accountType.equalsIgnoreCase("checking")) {
            accountNumber = "CA" + String.format("%03d", nextAccountNumber++);
            newAccount = new CheckingAccount(accountNumber, initialBalance, customerId);
        } else {
            return null;
        }
        
        customer.addAccount(newAccount);
        accounts.put(accountNumber, newAccount);
        
        return accountNumber;
    }
    
    public void unblockCustomer(String customerId) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            customer.unblock();
        }
    }
    
    public void registerCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }
    
    public void addAccount(BankAccount account) {
        accounts.put(account.getAccountNumber(), account);
    }
}
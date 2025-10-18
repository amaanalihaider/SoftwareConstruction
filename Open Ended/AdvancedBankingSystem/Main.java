/**
 * Main class for Task 2 - Advanced Banking System with Transfers and Administration
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Syed Amaan Ali's Advanced Banking System ===");
        System.out.println(">> Complete Banking Solution with Transfers & Administration");
        System.out.println("\n>> Your Account Credentials:");
        System.out.println("Customer ID: SA001, PIN: 1234 (Primary Account - Syed Amaan Ali)");
        System.out.println("Customer ID: SA002, PIN: 5678 (Savings Account - Syed Amaan Ali)");
        System.out.println("Customer ID: SA003, PIN: 9999 (Business Account - Syed Amaan Ali)");
        System.out.println("\n>> Administrator Access:");
        System.out.println("Username: admin, Password: password");
        System.out.println("========================================================");
        
        Bank bank = new Bank();
        ATM atm = new ATM(bank);
        atm.start();
    }
}
/**
 * Main class for Task 1 - Banking System
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Syed Amaan Ali's Banking System ===");
        System.out.println("Welcome to Your Personal ATM & Account Management System");
        System.out.println("\n>> Your Account Credentials:");
        System.out.println("Customer ID: SA001, PIN: 1234 (Primary Account - Syed Amaan Ali)");
        System.out.println("Customer ID: SA002, PIN: 5678 (Savings Account - Syed Amaan Ali)");
        System.out.println("Customer ID: SA003, PIN: 9999 (Business Account - Syed Amaan Ali)");
        System.out.println("=====================================================");
        
        Bank bank = new Bank();
        ATM atm = new ATM(bank);
        atm.start();
    }
}
package Assignments_oop.java;

public class Main {
    public static void main(String[] args) {
        // 1. Creating objects using constructors
        BankAccount acc1 = new BankAccount("ACC1001", "Amina Kamau", "Savings", 15000.0);
        BankAccount acc2 = new BankAccount(); // Using default constructor

        // 2. Modifying appropriate attributes using setters
        acc2.setAccountNumber("ACC1002");
        acc2.setAccountHolder("Brian Ochieng");
        acc2.setAccountType("Current");

        // 3. Accessing account information using getters
        System.out.println("Account 1 Holder: " + acc1.getAccountHolder());
        System.out.println("Account 2 Number: " + acc2.getAccountNumber());

        // Display initial details
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // 4. Depositing money
        acc1.deposit(5000.0);
        acc2.deposit(10000.0);

        // 5. Withdrawing money
        acc1.withdraw(3000.0);

        // 6. Handling invalid transactions
        System.out.println("\n--- Testing Invalid Transactions ---");
        acc1.deposit(-500.0);          // Negative deposit
        acc1.withdraw(-200.0);         // Negative withdrawal
        acc2.withdraw(50000.0);        // Overdraft (exceeds balance)
        acc2.setAccountHolder("");     // Empty account holder

        // Final account states
        System.out.println("\n--- Final Account Details ---");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
    }
}
    


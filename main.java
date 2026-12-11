public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("ACC001", "Amina", "Savings", 20000);
        BankAccount account2 = new BankAccount("ACC002", "Brian", "Current", 5000);

        System.out.println(account1.getAccountHolder());
        System.out.println(account1.getBalance());

        account2.setAccountHolder("Brian Otieno");

        account1.deposit(3000);
        account1.withdraw(5000);

        account1.deposit(-100);
        account2.withdraw(100000);

        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}
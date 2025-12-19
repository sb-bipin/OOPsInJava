public class BankAccount {

    public void deposit() {
        System.out.println("Money is deposited in your account.");
    }

    public void withdraw(double amount) {
        System.out.println("Rs." + amount + " is withdrawn from your account.");
    }

    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit();
        bankAccount.withdraw(250);
    }

}

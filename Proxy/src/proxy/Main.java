package proxy;


public class Main {

    public static void main(String[] args) {

        BankAccount userAccount = new BankAccountProxy(1000.0, true);

        System.out.println("Initial Balance: $" + userAccount.getBalance());

        userAccount.deposit(500.0);

        userAccount.withdraw(200.0);

        System.out.println("Final Balance: $" + userAccount.getBalance());

        System.out.println("--------------------");

        BankAccount unauthorizedAccount = new BankAccountProxy(1000.0, false);

        unauthorizedAccount.withdraw(200.0);

        unauthorizedAccount.deposit(500.0);

        System.out.println("Balance: $" + unauthorizedAccount.getBalance());
    }
}

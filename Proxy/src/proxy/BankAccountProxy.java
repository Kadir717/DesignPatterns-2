package proxy;


public class BankAccountProxy implements BankAccount {

    private RealBankAccount realAccount;
    private boolean authenticated;

    public BankAccountProxy(double initialBalance, boolean authenticated) {
        this.realAccount = new RealBankAccount(initialBalance);
        this.authenticated = authenticated;
    }

    @Override
    public void withdraw(double amount) {
        if (authenticated) {
            realAccount.withdraw(amount);
        } else {
            System.out.println("Access denied! Authentication required.");
        }
    }

    @Override
    public void deposit(double amount) {
        if (authenticated) {
            realAccount.deposit(amount);
        } else {
            System.out.println("Access denied! Authentication required.");
        }
    }

    @Override
    public double getBalance() {
        if (authenticated) {
            return realAccount.getBalance();
        } else {
            System.out.println("Access denied! Authentication required.");
            return -1;
        }
    }
}

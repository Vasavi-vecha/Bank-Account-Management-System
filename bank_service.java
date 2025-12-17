import java.util.HashMap;

public class BankService {

    private HashMap<Integer, BankAccount> accounts = new HashMap<>();

    public void createAccount(int accNo, String name) {
        if (accounts.containsKey(accNo)) {
            throw new IllegalArgumentException("Account already exists");
        }
        accounts.put(accNo, new BankAccount(accNo, name));
        System.out.println("Account created successfully!");
    }

    public void deposit(int accNo, double amount) {
        BankAccount acc = getAccount(accNo);
        acc.deposit(amount);
        System.out.println("Amount deposited successfully!");
    }

    public void withdraw(int accNo, double amount) {
        BankAccount acc = getAccount(accNo);
        acc.withdraw(amount);
        System.out.println("Amount withdrawn successfully!");
    }

    public void checkBalance(int accNo) {
        BankAccount acc = getAccount(accNo);
        System.out.println("Current Balance: " + acc.getBalance());
    }

    private BankAccount getAccount(int accNo) {
        if (!accounts.containsKey(accNo)) {
            throw new IllegalArgumentException("Account not found");
        }
        return accounts.get(accNo);
    }
}

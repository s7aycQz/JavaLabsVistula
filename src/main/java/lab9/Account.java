package lab9;

public class Account {
    private String owner;
    private int balance;
    private String accountNumber;

    public Account(String owner, int balance, String accountNumbers){
        this.owner = owner;
        this.balance = balance;
        this.accountNumber = accountNumbers;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void transfer(int amount) throws NotEnoughMoneyException{
        if (amount > balance) {
            throw new NotEnoughMoneyException(
                    "Transfer failed: Insufficient funds. Requested: " + amount + ", Available: " + balance
            );
        }
        balance -= amount;
        System.out.println("Transfer of " + amount + " completed successfully.");
    }
}

public class Account {
    private String accountNumber;
    private int balance;

    public Account(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void withdraw(int amount) {
        balance += amount;
    }
    public void deposit(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("출금 완료");
        } else {
        }
    }
    public String getAccountNumber() {
        return  accountNumber;
    }

    public int getBalance() {
        return  balance;
    }
}
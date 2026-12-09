public class Account {
    private String accountNumber;
    private int balance;

    public Account(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("올바른 금액을 입려주새요.");
        } else {
            balance += amount;
            System.out.println("입금 완료");
        }
    }
    public void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("올바른 금액을 입력주세요.");
        } else if (balance >= amount) {
            balance -= amount;
            System.out.println("출금 완료");
        } else {
            System.out.println("잔액이 부족합니다.");
        }
    }
    public String getAccountNumber() {
        return  accountNumber;
    }

    public int getBalance() {
        return  balance;
    }
}
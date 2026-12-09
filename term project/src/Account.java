public class Account {
    private String accountNumber;
    private int balance;
    private int depositCount;
    private int withdrawCount;

    public Account(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.depositCount = 0;
        this.withdrawCount = 0;
    }
    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("올바른 금액을 입려주세요.");
        } else {
            balance += amount;
            depositCount++;
            System.out.println("입금 완료");
            System.out.println("현재 잔액: " + balance + "원");
        }
    }
    public void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("올바른 금액을 입력해주세요.");
        } else if (balance >= amount) {
            balance -= amount;
            withdrawCount++;
            System.out.println("출금 완료");
            System.out.println("현재 잔액: " + balance + "원");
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

    public int getDepositCount() {
        return  depositCount;
    }

    public int getWithdrawCount() {
        return withdrawCount;
    }
}
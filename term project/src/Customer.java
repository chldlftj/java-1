public class Customer {
    private String name;
    private Account account;

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }
    public void showAccountInfo() {
        System.out.println("고객 이름: " + name);
        System.out.println("계좌번호: " + account.getAccountNumber());
        System.out.println("현재 잔액: " + account.getBalance() + "원");
    }
    public String getName() {
        return name;
    }

    public void showTransactionInfo() {
        System.out.println("---거래 통계---");
        System.out.println("고객 이름: " + getName());
        System.out.println("입금 횟수: " + account.getDepositCount() + "회");
        System.out.println("출금 횟수: " + account.getWithdrawCount() + "회");
        System.out.println("총 입금 금액: " + account.getTotalDeposit() + "원");
        System.out.println("총 출금 금액: " + account.getTotalWithdraw() + "원");
    }
}
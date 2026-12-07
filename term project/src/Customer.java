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
}
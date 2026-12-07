public class Main {
    public static void main(String[] args) {
        Account account = new Account("1001", 10000);
        Customer customer = new Customer("최일서", account);

        System.out.println("은행 계좌 관리 프로그램");
        System.out.println("고객 및 계좌 생성 완료");

        account.deposit(5000);
        System.out.println("5000원 입금 완료");

    }
}
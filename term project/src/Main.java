import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Account account = new Account("1001", 10000);
        Customer customer = new Customer("최일서", account);

        while (true) {
            showMenu();

            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("입금할 금액: ");
                int amount = scanner.nextInt();
                account.deposit(amount);

            } else if (choice == 2) {
                System.out.print("출금할 금액: ");
                int amount = scanner.nextInt();
                account.withdraw(amount);

            } else if (choice == 3) {
                customer.showAccountInfo();

            } else if (choice == 4) {
                customer.showTransactionInfo();

            } else if (choice == 5) {
                System.out.println("프로그램을 종료합니다.");
                break;

            } else {
                System.out.println("잘못된 메뉴입니다.");
            }
        }

        scanner.close();
    }
    public  static void showMenu() {
        System.out.println("---은행 계좌 관리 프로그램---");
        System.out.println("1. 입금");
        System.out.println("2. 출금");
        System.out.println("3. 계좌 조회");
        System.out.println("4. 거래 통계");
        System.out.println("5. 종료");
        System.out.print("메뉴 선택:");
    }

}
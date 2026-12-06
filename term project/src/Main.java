import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=========================");
        System.out.println("   은행 계좌 관리 프로그램");
        System.out.println("=========================");
        System.out.println("1. 계좌 생성");
        System.out.println("2. 계좌 조회");
        System.out.println("3. 입금");
        System.out.println("4. 출금");
        System.out.println("5. 송금");
        System.out.println("6. 전체 계좌 조회");
        System.out.println("0. 프로그램 종료");
        System.out.println("=========================");

        System.out.print("메뉴 선택: ");
        int menu = sc.nextInt();

        System.out.println("선택한 메뉴: " + menu);

        sc.close();
    }
}
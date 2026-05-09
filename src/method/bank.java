package method;

import java.util.Scanner;

public class bank {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        int money = 0;
        int choise;
        while (true){
            System.out.println("--------------------------");
            System.out.println("1.입금 | 2.출금 | 3.잔액 확인 | 4.종료");
            System.out.println("--------------------------");
            System.out.print("선택: ");

            choise = scanner.nextInt();

            switch (choise) {
                case 1:
                    money = put_money(money);
                    break;
                case 2:
                    money = give_money(money);
                    break;
                case 3:
                    check_money(money);
                    break;
                case 4:
                    System.out.println("시스템을 종료합니다.");
                    return;
                default:
                    System.out.println("올바른 선택이 아닙니다. 다시 선택해주세요.");
            }
        }
    }

    public static int put_money(int money){
        System.out.print("입금액을 입력하세요: ");
        int putting_money = scanner.nextInt();
        money += putting_money;
        System.out.printf("%d원을 입금하였습니다. 현재 잔액: %d원\n", putting_money, money);
        return money;
    }

    public static int give_money(int money){
        System.out.print("출금액을 입력하세요: ");
        int giving_money = scanner.nextInt();
        if(giving_money <= money){
            money -= giving_money;
            System.out.printf("%d원을 출금하였습니다. 현재 잔액: %d원\n", giving_money, money);
            return money;
        }
        else {
            System.out.printf("%d원을 출금하려 했으나 잔액이 부족합니다.\n", giving_money);
            return money;
        }
    }

    public static void check_money(int money){
        System.out.printf("현재 잔액: %d원\n", money);
    }
}

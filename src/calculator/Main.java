package calculator;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean first = true;
        double first_num = 0;
        double second_num;
        String input;

        while (true){
            if(first){
                System.out.println("숫자 연산자 숫자 형태로 써주세요. 연산자 위치에 @를 쓰면 계산기를 종료하고, C를 쓰면 초기화해요.");
                first_num = scanner.nextDouble();
                first = false;
            }
            else {
                if(first_num == (int) first_num){
                    System.out.printf("현재 입력된 숫자는 %d입니다.\n%d ", (int) first_num, (int) first_num);
                }
                else {
                    System.out.printf("현재 입력된 숫자는 %f입니다.\n%f ", first_num, first_num);
                }
            }

            input = scanner.next();
            second_num = scanner.nextDouble();

            if(input.equals("@")){
                System.out.println("계산기를 종료합니다.");
                return;
            }
            else if(input.equals("C")){
                first_num = 0;
                first = true;
                continue;
            }
            else {
                if(input.equals("+")) {
                    first_num = plus(first_num, second_num);
                }
                else if(input.equals("-")) {
                    first_num = minus(first_num, second_num);
                }
                else if(input.equals("*")) {
                    first_num = multiple(first_num, second_num);
                }
                else if(input.equals("/")) {
                    first_num = divide(first_num, second_num);
                }
            }
        }
    }

    public static double plus(double first_num, double second_num){
        double result = first_num + second_num;

        // 첫번째 숫자 int double 결정
        if(first_num == (int)first_num) System.out.print((int) first_num);
        else System.out.print(first_num);

        System.out.print(" + ");

        // 두번째 숫자 int double 결정
        if(second_num == (int)second_num) System.out.print((int) second_num);
        else System.out.print(second_num);

        if(result == (int) result) {
            System.out.printf("는 %d입니다.\n", (int) result);
        }
        else {
            System.out.printf("는 %f입니다.\n", result);
        }
        return result;
    }

    public static double minus(double first_num, double second_num){
        double result = first_num - second_num;

        // 첫번째 숫자 int double 결정
        if(first_num == (int)first_num) System.out.print((int) first_num);
        else System.out.print(first_num);

        System.out.print(" - ");

        // 두번째 숫자 int double 결정
        if(second_num == (int)second_num) System.out.print((int) second_num);
        else System.out.print(second_num);

        if(result == (int) result) {
            System.out.printf("는 %d입니다.\n", (int) result);
        }
        else {
            System.out.printf("는 %f입니다.\n", result);
        }
        return result;
    }

    public static double multiple(double first_num, double second_num){
        double result = first_num * second_num;

        // 첫번째 숫자 int double 결정
        if(first_num == (int)first_num) System.out.print((int) first_num);
        else System.out.print(first_num);

        System.out.print(" * ");

        // 두번째 숫자 int double 결정
        if(second_num == (int)second_num) System.out.print((int) second_num);
        else System.out.print(second_num);

        if(result == (int) result) {
            System.out.printf("는 %d입니다.\n", (int) result);
        }
        else {
            System.out.printf("는 %f입니다.\n", result);
        }
        return result;
    }

    public static double divide(double first_num, double second_num){
        double result = first_num / second_num;

        // 첫번째 숫자 int double 결정
        if(first_num == (int)first_num) System.out.print((int) first_num);
        else System.out.print(first_num);

        System.out.print(" / ");

        // 두번째 숫자 int double 결정
        if(second_num == (int)second_num) System.out.print((int) second_num);
        else System.out.print(second_num);

        if(result == (int) result) {
            System.out.printf("는 %d입니다.\n", (int) result);
        }
        else {
            System.out.printf("는 %f입니다.\n", result);
        }
        return result;
    }
}

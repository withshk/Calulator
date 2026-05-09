package array;

import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int count_row;
        int count_column;


        while(true){
            System.out.println("몇 행 몇 열을 사용하시겠습니까?");

            System.out.print("사용할 행 입력: ");
            count_row = scanner.nextInt();
            System.out.print("사용할 열 입력: ");
            count_column = scanner.nextInt();

            if(count_row < 1 || count_column < 1){
                System.out.println("1보다 작은 숫자는 안돼요");
                continue;
            }
            else break;
        }



        int[][] arr = new int[count_row][count_column];

        System.out.println(count_row + "행 " + count_column + "열을 사용합니다.");

        for(int i = 0; i < count_row; i++){
            for(int j = 0; j < count_column; j++){
                System.out.println((i + 1) + "행 " + (j + 1) + "열에 입력할 숫자를 쓰세요: ");
                arr[i][j] = scanner.nextInt();
            }
        }

        System.out.println("입력을 끝냈으니 출력할게요");

        for(int i = 0; i < count_row; i++){
            for(int j = 0; j < count_column; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }
}

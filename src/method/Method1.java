package method;

public class Method1 {
    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int c = 3;

        int sum = add(a, b, c);
        double average = sum / 3.0;
        System.out.println("평균값: " + average);

        int x = 15;
        int y = 25;
        int z = 35;

        sum = add(x, y, z);
        average = sum / 3.0;
        System.out.println("평균값: " + average);
    }

    public static int add(int a, int b, int c){
        int sum = a + b + c;
        System.out.println(sum);
        return 0;
    }

    public static double average(int a, int b, int c){
        return 0;
    }
}

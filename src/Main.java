import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = 100, y = 200, temp = 0;
        System.out.println("before the swaping number");
        System.out.println("A values" + x);
        System.out.println("B values" + y);

        System.out.println("After  the swaping number");
        temp = x;
        x = y;
        y = temp;


        System.out.println("A values" + x);
        System.out.println("B values" + y);
        int[] sum = swapvalue(100, 300);
        System.out.println("here the vaye" + sum[0]);
        System.out.println("here the vaye" + sum[1]);

    }


    static int[] swapvalue(int x, int y) {

        int temp = 0;
        temp = x;
        x = y;
        y = temp;
        return new int[]{x, y};
    }


}
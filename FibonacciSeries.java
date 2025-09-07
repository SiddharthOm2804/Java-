import java.util.Scanner;

public class FibonacciSeries {
        public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();

        int a = 0;
        int b = 1;

        System.out.print(a+ " ");

        if (n > 1) {
            for (int  i=2;i<=n;i++){
                System.out.print (b+" ");

                int temp = b;
                b = a+b;
                a = temp;
            }
        }

    }
}
import java.util.Scanner;

public class Sumoddnumber1ton {

    public static void calcSum(int n){

        int sum = 0;
        for(int i=1;i<=n;i=i+2){
            System.out.println(i);
            sum = sum + i;
        }
        System.out.println(sum);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);{
            int n = scn.nextInt();

            calcSum(n);
        }
    }
}
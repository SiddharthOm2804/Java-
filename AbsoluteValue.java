package Conditional;
import java.util.Scanner;
public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if (n>0) {
            System.out.println("Absolute Value of "+n+" is "+n);
        }else{
            int a = n;
            System.out.println("Absolute value of "+a+" is "+n*-1);
        }
    }
}

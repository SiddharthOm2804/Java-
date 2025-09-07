package Conditional;
import java.util.Scanner;
public class TwoDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        if (n>9&&n<100) {
            System.out.println("Number is two digit");
        }else{
            System.out.println("Number is not a two digit");
        }
    }
}

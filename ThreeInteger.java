package Conditional;
import java.util.Scanner;
public class ThreeInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
        System.out.print("Enter the Second number : ");
        int b = sc.nextInt();
        System.out.print("Enter the third number : ");
        int c = sc.nextInt();
        if(a>b && a>c){
            System.out.println("First number is Greater.");
        }else if (b>a && b>c) {
            System.out.println("Second number is Greater.");
        }else{
            System.out.println("Third number is Greater.");
        }
    }
}

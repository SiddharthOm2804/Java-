package Conditional;
import java.util.Scanner;
public class DivisibleBy5and3 {
   /* public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if (n%5==0 && n%3==0) {
            System.out.println("Number is divisible by both");
        }else{
            System.out.println("Not divisible");
        }
    }*/
    /*public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if (n%5==0 && n%3!=0) {
            System.out.println("Number is divisible by 5 But not 3");
        }else if(n%5==0&&n%3==0){
            System.out.println("Number is Divisible by both");
        }else{
            System.out.println("Not divisible");
    }
}*/
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number : ");
    int n = sc.nextInt();
    if (n%5==0 || n%3==0) {
        System.out.println("Number is divisible by Either 5 or 3");
    }else{
        System.out.println("Not divisible");
}
}
}

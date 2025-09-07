package Conditional;
import java.util.Scanner;
public class DivisibleBy5 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        if(n>0){
            if (n%5==0) {
                System.out.println("Divisible by 5");
            }else{
                System.out.println("Not Divisible by 5");
            }
        }else{
            System.out.println("Enter a positive number");
        }
    }
}

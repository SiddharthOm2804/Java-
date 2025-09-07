package Conditional;
import java.util.Scanner;
public class SidesofTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First side : ");
        int a = sc.nextInt();
        System.out.print("Enter the Second side : ");
        int b = sc.nextInt();
        System.out.print("Enter the Third side : ");
        int c = sc.nextInt();
        if (a+b>c || a+c>b || b+c>a) {
            System.out.println("Triangle is formed.");
        }else{
            System.out.println("Triangle not Formed");
        }
    }
}

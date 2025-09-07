package Conditional;
import java.util.Scanner;
public class PointOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = 2 ,y =5 , r = 15;
        System.out.print("Enter the point : ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int d = (x1-x)*(x1-x) + (y1-y)*(y1-y);
        if(d==r){
            System.out.println("Lies on the Circumference.");
        }else{
            if (d>r) {
                System.out.println("Lies outside the circle");
            }else{
                System.out.println("Inside the Circle");
            }
        }
    }
}

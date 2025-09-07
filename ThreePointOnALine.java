package Conditional;
import java.util.Scanner;
public class ThreePointOnALine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the points : ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int m1 = (y2-y1)/(x2-x1);
        int m2 = (y3-y1)/(x3-x1);
        if (m1==m2) {
            System.out.println("Points lies on a stright line.");
        }else{
            System.out.println("Not Lies on a line");
        }
    }
}

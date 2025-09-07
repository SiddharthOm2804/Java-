package Conditional;
import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year : ");
        int Year = sc.nextInt();
        if (Year%4==0) {
            if (Year%100==0) {
                if (Year%400==0) {
                    System.out.println(Year+" is Leap Year");
                }else{
                    System.out.println(Year+" 1996Is Not a leap year");
                }
            }else{
                System.out.println(Year+" Is a leap year");
            }
        }else{
            System.out.println(Year+" Not a leap year");
        }
    }
}

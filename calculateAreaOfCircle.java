import java.util.Scanner;

public class calculateAreaOfCircle{
    public static void calcArea(int r){
       int Area = (22/7)*r*r;
       System.out.println(Area);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter Radius : ");
            int r = scn.nextInt();

            calcArea(r);
        
    }
}
package Conditional;
import java.util.Scanner;
public class AreaPerimeterOfRectangle {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter Length : ");
    int l = sc.nextInt();
    System.out.print("Enter Breath : ");
    int b = sc.nextInt();
    int Area =  l*b;
    int Perimeter = 2*(l+b);
    if (Area>Perimeter) {
        System.out.println("Area of  rectangle is greater than the perimeter.");
    }else{
        System.out.println("Perimetr is Greater.");
    }
   } 
}

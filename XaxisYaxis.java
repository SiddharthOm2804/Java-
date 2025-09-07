package Conditional;
import java.util.Scanner;;
public class XaxisYaxis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the points : ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        if(x==0){
            if(y!=0){
                System.out.println("Lies on Y-Axis");
            }else{
                System.out.println("Lies on Origin");
            }
        }else{
            if(y==0){
                System.out.println("Lies on X-Axis");
            }else{
                System.out.println("Lies on XY-Plane");
            }
        }
    }
}

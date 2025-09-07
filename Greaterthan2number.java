import java.util.*;

public class Greaterthan2number {

    
 
    public static void greaterNum(int a, int b) {
        if (a>b){
            System.out.println(a+1);
        }else if (b>a){
            System.out.println(b+1);
        }else if (a==b){
            System.out.println(a+1);
        }else {
            System.out.println("Invalid Number");
        }
    }

    public static void main(String[] args) {
        
        Scanner scn = new Scanner(System.in);
        int a = scn.nextInt();
        int b = scn.nextInt();

        greaterNum(a, b);
    }

    
}
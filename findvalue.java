import java.util.Scanner;

public class findvalue {
    public static void findValue(int n,int x){
        
        System.out.println( Math.pow(n, x) );
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int x = scn.nextInt();

        findValue(n, x);
    }
}
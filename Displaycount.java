import java.util.Scanner;

public class count {

    public static void displayCount(int n){
    int positve = 0;
    int negative = 0;
    int zero = 0;
        for(int i=-10;i<=n;i++){
        if(i>0){
            positve++;            
        } else if (i<0){
            negative++;
        }else {
            zero++;
        }
    }
        System.out.println("Positive :"+positve);
        System.out.println("Negative :"+negative);
        System.out.println("Zero :"+zero);
    
}
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int number [] = new int [n];

        for (int j=0;j<n;j++){
            number [i] = scn.nextInt();
        }
        displayCount(n);

    }
}
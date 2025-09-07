import java.util.Scanner;

public class OutputInputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int[] arr ={5,-8,2,67,43,-97};
        // int n = arr.length;
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i] + " ");
        // }
        int[] Siddharth = new int[7];
        int n =  Siddharth.length;
        // Default Values
        // for (int i=0;i<n;i++){
        //     System.out.print(Siddharth[i]+ " ");
        // }
        //Input
        for (int i=0;i<n;i++){
            Siddharth[i] = sc.nextInt();
        }
        //Print
        for ( int i = 0; i < Siddharth.length; i++){     
        System.out.println(Siddharth[i]);
        }
    }
}

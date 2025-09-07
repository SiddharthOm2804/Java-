import java.util.Scanner;

public class MultiplyOFArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Mul = 1;
        //Input
        System.out.print("Enter the Size: ");
        int n = sc.nextInt();
        //Assign
        int[] arr = new int[n];
        System.out.print("Enter the Elements : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        //Sum Concept
        for (int i = 0; i < arr.length; i++) {
            Mul*=arr[i];
        }
        //Print
        System.out.println(Mul);
    }
}

import java.util.Scanner;

public class MultiplyOddAddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the Elements : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] =  sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]%2==0) {
                arr[i] += 2;
            }else{
                arr[i] *= 10;
            }
        System.out.print(arr[i] + " ");
        }
    }
}

import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args) {
        int[] arr = {4,5,4,257,6,476,66,632};
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();
        int n = arr.length;
        d %= n;
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        reverse(arr,0,n-1);
        for(int ele : arr)System.out.print(ele + " ");
    }
    public static void reverse(int[] arr, int i , int j) {
        while (i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}

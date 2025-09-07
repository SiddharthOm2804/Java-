import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int[] arr = {1,2,564,54,65,35,93};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1 ; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Sum of "+arr[i]+" "+arr[j]+" is target");
                }
            }
        }
    }
}

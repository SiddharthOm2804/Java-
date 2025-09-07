import java.util.Arrays;

public class ShallowCopyDeepCopy {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40};
        // int[] x = arr; // X is Shallow Copy of arr
        // x[0] = 100;
        int[] deep = Arrays.copyOf(arr, arr.length); // Deep Copy
        deep[0] = 100;
        System.out.println(arr[0]);
        System.out.println(deep[0]);
    }
}

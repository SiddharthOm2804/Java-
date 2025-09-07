import java.util.ArrayList;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {0,0,1,1,1,2,2,3,3,4,4,4,4,5,5,6,4,6,4};
        int Count = 1;
        for (int i = 0; i < arr.length - 2  ; i++) {
            if (arr[i] + 1==arr[i+1]) Count ++;
            // if (arr[i]==arr[i+2]) i++;
        }
        System.out.println(Count);
        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = arr[0]; i < Count; i++) {
            nums.add(i);
        }
        System.out.println(nums);
    }
}

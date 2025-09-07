public class Reverse {
    public static void main(String[] args) {
        int[] arr = {6,8,1,2,4,4,9};
        System.out.println("Before REversing.......");
        for (int ele : arr)System.out.print(ele+" ");
        System.out.println();
        int temp;
        int j = arr.length-1;
        for (int i = 0; i < arr.length; i++) {
            if(i!=j){
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--;
            }
            else break;
        }
        System.out.println("After Reversing........");
        for (int ele : arr)System.out.print(ele+" ");
    }
}

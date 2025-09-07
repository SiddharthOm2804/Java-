public class ForEach {
    public static void main(String[] args) {
        int[] arr = {5,8,2,9,3,6};
        //It Create a Copy of the Array ||| No Change in Original One
        for(int ele : arr){ //For int element in array
            System.out.println(ele + " ");
        }
    }
}

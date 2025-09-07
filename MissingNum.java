public class MissingNum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6,7,8};
        long n = arr.length + 1;
        long sum = n*(n+1)/2;
        long arrsum = 0;
        for(int ele : arr) arrsum += ele;
        System.out.println((int)(sum - arrsum));
    }
}

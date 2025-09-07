public class SecondMaximum {
    public static void main(String[] args) {
        int[] arr = {4,10,10,6,3,8,5,4,5};
        int max = Integer.MIN_VALUE;
        int SecMax = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>max){ 
            SecMax = max;
            max = arr[i];
            }else if(arr[i]>SecMax && arr[i]!=max) SecMax = arr[i];       
        }
    System.out.println(max);
    System.out.println(SecMax);   
    }
}

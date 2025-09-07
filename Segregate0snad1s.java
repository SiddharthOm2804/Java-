public class Segregate0snad1s {
    public static void main(String[] args) {
        int[] arr = {0,0,1,1,0,1,0,0,0,0,1,1,1,1};
         int numberofZeros = 0;
        int numberofOness = 0;
        for(int ele : arr){
            if(ele == 0) numberofZeros++;
            else numberofOness++;
        }
        for(int i=0;i<numberofZeros;i++){
            arr[i] = 0;
        }
        for(int i = numberofZeros ; i<arr.length;i++){
            arr[i] = 1;
        }
    for (int ele : arr) System.out.print(ele+" ");
    }
}

import java.util.*;
public class SearchInArray {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int found = 0;
        int[] arr = {1,2,58,2,9,4,667};
        System.out.print("Enter the number to b e search : ");
        int n = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==n) {
                found++;    
            }
        }
        if (found>0) {
            System.out.println("Number Exists");
        }else{
            System.out.println("Not Exists");
        }
    }
}

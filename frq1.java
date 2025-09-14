import java.util.*;
public class frq1 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the number of elements in the array");
        int a1 = scn.nextInt();
        int[] arr = new int[a1];
        System.out.println("enter the elements of the array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scn.nextInt();
        }
        frq1 obj = new frq1();
        int[] result=obj.rq1(arr);
        System.out.println("array after removing duplicates: ");
        for(int i:result){
            System.out.println(i+" ");
        }
    }
    public int[] rq1(int[] arr){
        int[] result = new int[arr.length];
        int index = 0;
        for (int i = 0; i < result.length; i++) {
            boolean duplicate = false;
            for (int j = 0; j < result.length; j++) {
                if (arr[i]== result[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                result[index] = arr[i];
                index++;
            }
        }
        int [] trimmedResult= new int[index];
        for (int i = 0; i < trimmedResult.length; i++) {
            trimmedResult[i]=result[i];
        }
        return trimmedResult;
    }
}

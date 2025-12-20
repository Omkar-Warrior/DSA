package Arrays;
import java.util.*;

public class RotateArray {
    public static void reverseArray(int i,int j,int arr[]){
        while (i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,4,9,0,6,8};
        int d=3;
        reverseArray(0,d-1,arr);
        System.out.println(Arrays.toString(arr));//[4, 2, 1, 9, 0, 6, 8]
        reverseArray(d,arr.length-1,arr);
        System.out.println(Arrays.toString(arr));//[4, 2, 1, 8, 6, 0, 9]
        reverseArray(0,arr.length-1,arr);
        System.out.println("Given array is [1,2,4,9,0,6,8] and Rotated Array d=3 is " +
                "-->" +Arrays.toString(arr));//[9, 0, 6, 8, 1, 2, 4]


    }
}

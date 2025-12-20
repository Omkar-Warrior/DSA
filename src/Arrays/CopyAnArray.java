package Arrays;

public class CopyAnArray {
    public static void main(String[] args) {
        int arr[]={2,4,55,4,3};
        for(int i=0;i< arr.length;i++){
            System.out.println("Arr = " +arr[i]);
        }
        int brr[]=new int[arr.length];
        for(int i=0;i< arr.length;i++){
           brr[i]=arr[i];
        }
        for(int i=0;i< arr.length;i++){
            System.out.println("Brr = " +brr[i]);
        }
    }
}

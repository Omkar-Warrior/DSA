package Arrays;

public class LargestElement {
    public static void main(String[] args) {
        //Array input
        int arr[]={10, 7, 1, 9, 4};//Expected Output Maximum Number is 9
        int l=arr[0];
        for(int i=0;i< arr.length;i++){
            if(arr[i]>=l){
               l=arr[i];
            }
            else {

            }
        }
        System.out.println("This is the Largest Number of the Array :- "+l);
    }
}

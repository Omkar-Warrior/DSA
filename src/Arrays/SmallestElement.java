package Arrays;

public class SmallestElement {
    public static void main(String[] args) {
        //Array input
        int arr[]={10, 7, 1, 9, 4};//Expected Output Maximum Number is 9
        int s=arr[0];
        for(int i=0;i< arr.length;i++){
            if(arr[i]<s){
                s=arr[i];
            }
            else {

            }
        }
        System.out.println("This is the Smallest Number of the Array :- "+s);
    }
}

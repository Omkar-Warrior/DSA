package Arrays;

public class CountEvenAndOdd {
    public static void main(String[] args) {
        //Array input
        int arr[]={10, 7, 1, 9, 4};//Expected Output Maximum Number is 9
        int a=0;
        int b=0;
        for(int i=0;i< arr.length;i++){
             if(arr[i]%2==0){
                 a++;
             }
             else{
                 b++;
             }
        }
        System.out.println("Even Numbers Present in Array:- "+a);
        System.out.println("Odd Numbers Present in Array:- "+b);
    }
}

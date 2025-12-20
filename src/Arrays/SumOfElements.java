package Arrays;

public class SumOfElements {
    public static void main(String[] args) {
        //Array input
        int arr[]={10, 7, 1, 9, 4};//Expected Output Maximum Number is 9
        int sum=0;
        for(int i=0;i< arr.length;i++){
            sum+=arr[i];// sum=sum+arr[i]
        }
        System.out.println("Sum of the Array Elements:- "+sum);

    }
}

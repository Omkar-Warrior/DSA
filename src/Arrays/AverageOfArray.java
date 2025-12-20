package Arrays;

public class AverageOfArray {
    public static void main(String[] args) {
        //Array input
        int arr[]={10, 7, 1, 9, 4};//Expected Output Maximum Number is 9
        int sum=0;
        int avg;
        int n=arr.length;
        for(int i=0;i< arr.length;i++){
            sum+=arr[i];

        }
        System.out.println("Sum of the Array Elements:- "+sum);
        avg=sum/n;
        System.out.println("Average of the Array Elements:- "+avg);
    }
}

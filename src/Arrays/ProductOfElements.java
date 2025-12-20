package Arrays;

public class ProductOfElements{
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n= arr.length;
        int product=1;
        for(int i=0;i<n;i++){
          product*=arr[i];//in first iteration 1*1=1,
                          //in second iteration 1*2=2,
                         //in third iteration 2*3=6,
                        //in fourth iteration 6*4=24,
                        //in fifth iteration  24*5=120
        }

        System.out.println("Product of All Elements of the Array is :- "+product);//120
    }
}

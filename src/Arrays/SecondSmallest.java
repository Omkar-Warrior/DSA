package Arrays;

public class SecondSmallest {
    public static void main(String[] args) {
        int arr[]={56,55,21,11,2,33,12,89};
        int se=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<se){
                se=arr[i];
            }
        }
        System.out.println("Smallest Element " +se);

        int sse=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=se && arr[i]<sse){
                sse=arr[i];
            }
        }
        System.out.println("Second Smallest Element " +sse);
    }
}




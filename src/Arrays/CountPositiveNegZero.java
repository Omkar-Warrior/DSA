package Arrays;

public class CountPositiveNegZero {
    public static void main(String[] args) {
        int arr[]= {3, -2, 0, 5, -7, 0, 1};
        int posi=0;
        int neg=0;
        int zero=0;

        for (int i=0;i<arr.length;i++){
            if(arr[i]>0){
                posi++;
            } else if (arr[i]<0) {
                neg++;
            }
            else {
                zero++;
            }
        }

        System.out.println("Positive Numbers Present in the Array : - "+posi);
        System.out.println("Negative Numbers Present in the Array : - "+neg);
        System.out.println("Zero Numbers Present in the Array : - "+zero);

    }
}

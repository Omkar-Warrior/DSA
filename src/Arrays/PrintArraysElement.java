package Arrays;

public class PrintArraysElement {
    public static void main(String[] args) {
        int arr[]={121,2,3,888,965,45,65,589};

        int n=arr.length;
        System.out.println("Length Of Array Is :- " +n);//Find Out the Length of Array

        //Traverse Array And Print All Elements of The Array
        System.out.print("Elements Of The Array :- ");
        System.out.print("{ ");
        for(int i=0;i<n;i++) System.out.print(arr[i] + ",");
        System.out.println(" }");
    }
}

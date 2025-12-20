package Arrays;

public class SearchAnElementInArray {
    public static void main(String[] args) {
        int arr[]={10, 7, 1, 9, 4};//Expected Output Maximum Number is 9
        int search=9;
        int i=1;
        while(i>=1){
            if(search==arr[i]){
                System.out.println("Found :- "+arr[i]);

                break;
            }
            else i++;
        }

    }
}

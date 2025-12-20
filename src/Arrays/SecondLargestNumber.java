package Arrays;

public class SecondLargestNumber {
    public static void main(String[] args) {

        int arr[] = {10, 7, 1, 9, 4};

        // Step 1: Find the largest number
        int l = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > l) {
                l = arr[i];
            }
        }
        System.out.println("Largest Number: " + l);

        // Step 2: Find the second largest
        int sl = Integer.MIN_VALUE; // smallest possible value

        for (int i = 0; i < arr.length; i++) {
            // Condition for second largest:
            if (arr[i] != l && arr[i] > sl) {
                sl = arr[i];
            }
        }

        System.out.println("Second Largest Number: " + sl);
    }
}

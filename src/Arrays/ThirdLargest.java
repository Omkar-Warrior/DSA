package Arrays;

public class ThirdLargest {
    public static void main(String[] args) {

        int arr[] = {10, 7,56,55,54,8,98,87,77, 1, 9, 4};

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

        int tl = Integer.MIN_VALUE; // smallest possible value

        for (int i = 0; i < arr.length; i++) {
            // Condition for second largest:
            if (arr[i] != l && arr[i] != sl && arr[i] > tl) {
                tl = arr[i];
            }
        }

        System.out.println("Third Largest Number: " + tl);
    }
}

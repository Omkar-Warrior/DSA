package Arrays;

public class PrintFrequency {
    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 3, 1};

        for (int i = 0; i < arr.length; i++) {

            int count = 1;

            // Skip the element if it already appeared before
            boolean alreadyCounted = false;
            for (int k = 0; k < i; k++) {
                if (arr[k] == arr[i]) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (alreadyCounted)
                continue;

            // Count frequency
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            System.out.println(arr[i] + " → " + count + " times");
        }
    }
}

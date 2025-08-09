package algos.searching;

public class TwoUniqueElement {

    public static void findTwoUniques(int[] arr) {
        int xorAll = 0;
        int n1 = 0, n2 = 0;

        // Step 1: XOR all numbers
        for (int i = 0; i < arr.length; i++) {
            xorAll ^= arr[i];
        }

        // Step 2: Find rightmost set bit (rsb)
        int rsb = xorAll & -xorAll;

        // Step 3: Divide numbers into two groups
        for (int i = 0; i < arr.length; i++) {
            if ((arr[i] & rsb) != 0) {  // Bit is set
                n1 ^= arr[i];
            } else { // Bit is not set
                n2 ^= arr[i];
            }
        }

        // Step 4: Print result
        System.out.println("The Two Unique Elements are: " + n1 + ", " + n2);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 1};
        findTwoUniques(arr);
    }
}

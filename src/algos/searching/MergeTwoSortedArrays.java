package algos.searching;

import java.util.Arrays;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9};
        int[] b = {2, 4, 6};
        int[] merged = mergeTwoSortedArrays(a, b);
        System.out.println(Arrays.toString(merged));
    }

    public static int[] mergeTwoSortedArrays(int[] a, int[] b) {
        int n1 = a.length;
        int n2 = b.length;
        int[] mergedArray = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // Merge in sorted order
        while (i < n1 && j < n2) {
            if (a[i] <= b[j]) {
                mergedArray[k++] = a[i++];
            } else {
                mergedArray[k++] = b[j++];
            }
        }

        // Copy remaining elements from a
        while (i < n1) {
            mergedArray[k++] = a[i++];
        }

        // Copy remaining elements from b
        while (j < n2) {
            mergedArray[k++] = b[j++];
        }

        return mergedArray;
    }
}

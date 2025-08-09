package binary;

public class recursiveBinarySearch {

    public static int recursiveBinarySearch(int[] arr, int key, int s, int e) {
        if (s > e) {
            return -1; // element not found
        }

        int mid = s + (e - s) / 2;

        if (arr[mid] == key) {
            return mid; // key found at mid
        } else if (arr[mid] > key) {
            return recursiveBinarySearch(arr, key, s, mid - 1); // search left half
        } else {
            return recursiveBinarySearch(arr, key, mid + 1, e); // search right half
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11, 13};
        int key = 7;

        int result = recursiveBinarySearch(arr, key, 0, arr.length - 1);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found.");
        }
    }
}

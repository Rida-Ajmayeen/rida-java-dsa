package algos.searching;

public class SquareRootBinarySearch {

    public static int squareRootBinarySearch(int n) {
        int s = 0;
        int e = n;
        int ans = -1;

        while (s <= e) {
            int mid = s + (e - s) / 2;
            int square = mid * mid;

            if (square == n) {
                return mid;
            } else if (square > n) {
                e = mid - 1;
            } else {
                ans = mid; // store possible answer
                s = mid + 1;
            }
        }

        return ans; // returns floor value if perfect square not found
    }

    public static void main(String[] args) {
        int n = 35;
        System.out.println(squareRootBinarySearch(n));
    }
}

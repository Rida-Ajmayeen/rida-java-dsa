package Hamming;

public class Hammingweight {
 public static int hammingWeight(int n) {
	int count = 0;
	while ( n > 0) {
		if( ( n & 1) == 1) {
			count++;
		}
		n = n >> 1;
	}
	return count ;
}
	public static void main(String[] args) {
		int x;
		System.out.println(hammingWeight(x = 11));
		System.out.println(hammingWeight(x = 5));

		
	

	}

}

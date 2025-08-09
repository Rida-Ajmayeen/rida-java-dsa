package day51;

public class ZigZagPattern {
	
	public static void zigzag(int cols) {
		for ( int r=1; r<=3; r++) {
			for ( int c=1; c<=cols; c++) {
				if(( r==1 && c%4==3) || (r==2 && c%2==0) || (r==3 && c%4==1)) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
					
				}
			}
			System.out.println();
		}
	}
public static void main(String[] args) {
	ZigZagPattern pattern = new ZigZagPattern();
	pattern.zigzag(9);
	pattern.zigzag(13);
    pattern.zigzag(17);
}
}

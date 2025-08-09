package day51;

public class RightAngleTriangle {

	 
	    public static void main(String[] args) {
	        int rows = 5; // number of rows

	        // Normal right-angle triangle
	        for (int i = 1; i <= rows; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }
	    }
	}

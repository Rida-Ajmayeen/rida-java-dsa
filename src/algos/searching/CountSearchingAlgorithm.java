package algos.searching;

import java.util.Arrays;

public class CountSearchingAlgorithm {
        public static void countSort(int[] arr) {
        	int k = arr[0];
        	for (int i=1; i<arr.length; i++) {
        		if (arr[i]>k) {
        			
        		}
        		
        	}
        	int[] count = new int[k+1];
        	for (int i = 0; i<arr.length; i++) {
        		count[arr[i]]++;
        		
        	}
        	for(int i=1;i<=k;i++) {
        		count[i] += count[i-1];
        		
        	}
        	int[] output = new int[arr.length];
        			for(int i = arr.length-1; i>=0;i--) {
        				output[--count[arr[i]]] = arr[i];
        			}
        	//copy output back to input 
        	System.arraycopy(output,0,arr,0,arr.length);
        }
        	public static void main(String[] args) {
        		int[] arr = { 3,4,6,1,4,3,2,3,1};
        		System.out.println("Before: ");
        		System.out.println(Arrays.toString(arr));
        		countSort((arr));
        		System.out.println("After: ");
        		System.out.println(Arrays.toString(arr));
        	}
}

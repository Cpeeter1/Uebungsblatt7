package h2;

import java.util.Arrays;

public class H2_main {
	public static void main (String [] args) {
		
		int []a = {2,7 ,1 , 9, 3, 5, 2, 9, 2};
		int []b = {2,7 ,1 , 9, 3, 5, 2, 9, 2};
		int start = 6;
		int end = 5;
		int [] d = change(a, b, start, end);
System.out.println("Rückgabe von change " + Arrays.toString(d));

	}

	
	static public int [] change (int []a, int [] b, int start, int end) {
		
		
if ( end > start && Arrays.compare(a, b) != 0) {
	
	
	int [] c = a;
	return c; 
	
}
if (end > start && Arrays.compare(a, b) == 0) {
	for (int i=0; i<a.length-1; i++) {
		for (int j=0; j<a.length-1-i; j++) {
			if (a[j] >  a[j+1]) {
				int t = a[j];
				a[j] = a[j+1];
				a[j+1] = t;
				
			}
			
		}
		
	}
	
	int [] d = new int [end-start];
	
	for (int k = 0; k< d.length; k++) {
		d[k] = a[start+k];
			
	}
	return d; 
	
}
    int[]d = {}; 
	return d; 
	}

	}
	
	
	

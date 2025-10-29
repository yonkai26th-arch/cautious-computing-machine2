package h2;

public class H2_main {

	public static void main(String[] args) {
		int i = 13;
		int j = 12;
		int k = 11;
		int min = 4;
		int max = 5;
		
		if(i>j && i>k) { //für Maximum
			max = i; }
		else if(j>k) {
			max = j;
		}
		else
			max = k;
		System.out.println(max);
		
		
		
		if(i<j && i<k) { //für Minimum
			min = i; }
		else if(j<k) {
			min = j;
		}
		else
			min = k;
		System.out.println(min);

	}
}



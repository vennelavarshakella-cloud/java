package Recursion;

public class sum_of_natural_number {
	static int sum(int n ) {
		if(n==0) {
			return 0;
			
		}
		return (n+ sum(n-1));
		
		
		
	}
	public static void main(String args[]) {
		int n = sum(5);
		System.out.println(n);
	}
	
	


}

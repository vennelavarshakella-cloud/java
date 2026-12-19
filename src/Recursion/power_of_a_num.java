package Recursion;

public class power_of_a_num {
	static int power(int base , int k) {
		if (k==0) {
			return 1;
		}
		
		return base*power(base,k-1);
	}
	public static void main (String args[]) {
		int res = power(8,3);
		System.out.println(res);
	}
	

}

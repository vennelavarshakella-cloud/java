package Recursion;

public class reverse_digits {
	static int reverse(int n,int result) {
		if (n==0) {
			return result;
		}
		int digit = n%10;
		result = result*10 +digit;
		return  reverse(n/10,result);
	}
	public static void main(String[] args) {
		
		System.out.println(reverse(1234,0));
	}

}

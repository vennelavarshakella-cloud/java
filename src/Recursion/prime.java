package Recursion;

public class prime {
	static int isprime(int i ,int n) {
		if (n==i) {
			return 0;
			
		}
		if (n%i==0) {
			return 1;
		}
		return isprime(i+1,n);
	}
	public static void main(String args[]) {
		if(isprime(2,7)==0) {
			System.out.println("Yes,Its a prime");
		}
		else {
			System.out.println("No,Its not a prime");
		}
	}

}

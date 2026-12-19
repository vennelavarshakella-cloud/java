package Recursion;

public class palindrome {
	static boolean ispalindrome(String s,int left,int right) {
		if(left>=right) {
			return true;
		}
		if(s.charAt(left)!=s.charAt(right)) {
			return false;
		}
		return ispalindrome(s,left+1,right-1);
		

}
	public static void main(String args[]) {
		String s = new String("madam");
		if (ispalindrome(s,0,s.length()-1)) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");
		}
	}
	
}

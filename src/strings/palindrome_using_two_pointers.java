package strings;

public class palindrome_using_two_pointers {
	public static void main(String args[]) {
		String s = new String("madam");
		int left = 0;
		int right = s.length()-1;
		while(left<right) {
			if(s.charAt(left)==(s.charAt(right))) {
				left ++;
				right--;
				
				
			}
			else {
			System.out.println("its not a palindrome");
			
			
		}
		
	}
		System.out.println("Its a palindrome");

}
}

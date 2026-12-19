package strings;

public class palindrome {
	
		public static void main(String args[]) {
			String s = new String("madam");
			
			String rev = "";
			for(int i = s.length()-1; i>=0;i--) {
				rev += s.charAt(i);
			}
			if (s.equals(rev)) {
				System.out.println("its a palindrome");
			}
			else {
				System.out.println(" its not a palindrome");
				
			}
		}
		

}

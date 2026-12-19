package strings;

public class print_characters {
	public static void main(String args[]) {
		String s = new String("Hello");
		for(int i = 0; i<s.length();i++) {
			System.out.println(s.charAt(i));
		}
	}

}

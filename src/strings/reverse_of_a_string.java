package strings;

public class reverse_of_a_string {
	public static void main(String args[]) {
		String s = new String("Hello");
		for(int i = s.length()-1; i>=0;i--) {
			System.out.println(s.charAt(i));
		}
	}

}

package strings;

public class revese_string_String_bulider {
	public static void main(String args[]) {
		String s = new String("Hello");
		StringBuilder sb = new StringBuilder(s);
		String res = sb.reverse().toString();
		System.out.println(res);
		
	}

}

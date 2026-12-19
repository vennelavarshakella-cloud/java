package strings_methods;

public class using_length_method {
	public static void main(String args[]) {
		int count = 0;
		String s = new String("Hello World");
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=' ') {
				count++;
			}
			
		}
		System.out.println(count);
	}

}

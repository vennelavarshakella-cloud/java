package strings;

public class capitalize_fir_last_word_string {
	public static void main(String args[]) {
		String s = new String("hello world");
		String[] s1 = s.split("\\s+");
		String s2 = "";
		for(int i=0;i<s1.length;i++) {
			int length = s1[i].length();
			String first = s1[i].substring(0,1).toUpperCase();
			String rest  = s1[i].substring(1,length-1);
			String last = s1[i].substring(length-1).toUpperCase();
			s2 += first + rest  + last + " ";
			
					
			
		}
		System.out.println(s2);
		
	}

}

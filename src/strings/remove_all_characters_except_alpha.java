package strings;

public class remove_all_characters_except_alpha {
	
	public static void main(String[] args) {
	     String s = "hel1456lo56wor%^ld";
	     s=s.replaceAll("[^a-zA-Z]","");
	     System.out.println(s);
	   }
	}
	

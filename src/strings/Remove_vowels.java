package strings;

public class Remove_vowels {
	public static void main(String args[]) {
		
	
	String s= new String("hello");
	String s1="";
	s1=s.replaceAll("[aeiouAeiou]","");
	System.out.println(s1);

}
}

package string_methods;
import java.util.*;


public class count_words {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		s=s.trim();
		String[] words = s.split("\\s+");
		
		System.out.println(words.length);
		
	}

}

package strings;

import java.util.HashMap;
import java.util.Scanner;

public class non_repeating_char {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        String ans ="";
        for(int i =0;i<s.length();i++) {
        	char ch = s.charAt(i);
        	if(ch!=' ' && map.get(ch)==1) {
        		ans += ch;
        	}
        	
        	
        }
        System.out.println(ans);
    }
}
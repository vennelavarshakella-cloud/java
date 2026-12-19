package strings;

import java.util.*;

public class ferquency_of_string {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
        	char ch = s.charAt(i);
        	if (ch != ' ') {
        		map.put(ch,map.getOrDefault(ch,0)+1);
        		
        	}

            
            }
        System.out.println(map);
        }

        
    }

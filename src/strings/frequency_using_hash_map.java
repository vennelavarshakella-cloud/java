
package strings;

import java.util.HashMap;
import java.util.Scanner;

public class frequency_using_hash_map {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            if(ch!=' ') {

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        }

        System.out.println(map);
    }
}

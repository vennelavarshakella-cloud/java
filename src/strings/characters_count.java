
package strings;

public class characters_count {

    public static void main(String args[]) {

        String s = new String("hel&(lo");

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                count++;
            }
        }

        System.out.println(count);
    }
}

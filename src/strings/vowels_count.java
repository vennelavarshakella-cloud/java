
package strings;

public class vowels_count {

    public static void main(String args[]) {

        String s = new String("BhargavI");

        s = s.toLowerCase();

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == 'a' ||
                s.charAt(i) == 'e' ||
                s.charAt(i) == 'i' ||
                s.charAt(i) == 'o' ||
                s.charAt(i) == 'u') {

                count++;
            }
        }

        System.out.println(count);
    }
}

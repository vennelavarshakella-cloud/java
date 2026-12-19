package BackTracking;

public class subsequence {
	static void sequence(String s, int index, String ans) {

        if (index == s.length()) {
            return;
        }

        for (int i = index; i < s.length(); i++) {

            ans = ans + s.charAt(i);

            System.out.println(ans);

            sequence(s, i + 1, ans);

            // Backtracking
            ans = ans.substring(0, ans.length() - 1);
        }
    }

    public static void main(String args[]) {

        String s = "abc";

        sequence(s, 0, "");
    }

}

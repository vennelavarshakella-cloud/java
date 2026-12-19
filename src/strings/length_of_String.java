package strings;

public class length_of_String {

    public static void main(String args[]) {

        int count = 0;
        String s = new String("Hello");

        for(int i = 0; i < s.length(); i++) {
            count++;
        }

        System.out.println(count);
    }
}
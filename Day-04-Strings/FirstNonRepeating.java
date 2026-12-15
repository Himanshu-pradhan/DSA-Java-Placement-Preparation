
public class FirstNonRepeating {
    public static void main(String[] args) {

        String str = "swiss";

        int[] freq = new int[256];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        boolean found = false;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (freq[ch] == 1) {
                System.out.println("First non-repeating: " + ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating character");
        }
    }
}


public class RemoveDuplicates {
    public static void main(String[] args) {

        String str = "programming";

        boolean[] seen = new boolean[256];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!seen[ch]) {
                result.append(ch);
                seen[ch] = true;
            }
        }

        System.out.println("Original: " + str);
        System.out.println("Without duplicates: " + result);
    }
}

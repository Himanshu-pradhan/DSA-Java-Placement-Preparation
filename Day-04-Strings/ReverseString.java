
public class ReverseString {
    public static void main(String[] args) {

        String str = "Hello";
        StringBuilder result = new StringBuilder(str);

        System.out.println("Original: " + str);
        System.out.println("Reverse: " + result.reverse());
    }
}

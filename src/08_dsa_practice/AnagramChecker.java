import java.util.Arrays;

public class AnagramChecker {
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) return false;
        char[] a = first.toLowerCase().toCharArray();
        char[] b = second.toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("Listen", "Silent"));
    }
}

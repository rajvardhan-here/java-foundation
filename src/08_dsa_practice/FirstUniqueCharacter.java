public class FirstUniqueCharacter {
    public static int indexOfFirstUnique(String text) {
        int[] frequency = new int[Character.MAX_VALUE + 1];
        for (char ch : text.toCharArray()) frequency[ch]++;
        for (int i = 0; i < text.length(); i++)
            if (frequency[text.charAt(i)] == 1) return i;
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(indexOfFirstUnique("swiss"));
    }
}

public class LongestCommonPrefix {
    public static String find(String[] words) {
        if (words == null || words.length == 0) return "";
        String prefix = words[0];
        for (int i = 1; i < words.length; i++) {
            while (!words[i].startsWith(prefix)) {
                if (prefix.isEmpty()) return "";
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        System.out.println(find(new String[]{"flower", "flow", "flight"}));
    }
}

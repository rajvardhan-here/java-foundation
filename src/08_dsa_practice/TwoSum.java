import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] findPair(int[] numbers, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int needed = target - numbers[i];
            if (seen.containsKey(needed)) return new int[]{seen.get(needed), i};
            seen.put(numbers[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] pair = findPair(new int[]{2, 7, 11, 15}, 9);
        System.out.println(pair[0] + ", " + pair[1]);
    }
}

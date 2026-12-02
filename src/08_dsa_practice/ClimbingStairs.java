public class ClimbingStairs {
    public static int ways(int steps) {
        if (steps < 0) throw new IllegalArgumentException("Steps cannot be negative");
        if (steps <= 1) return 1;
        int twoBack = 1, oneBack = 1;
        for (int i = 2; i <= steps; i++) {
            int current = oneBack + twoBack;
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    public static void main(String[] args) {
        System.out.println(ways(5));
    }
}

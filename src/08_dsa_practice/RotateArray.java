import java.util.Arrays;

public class RotateArray {
    public static void rotateRight(int[] values, int steps) {
        if (values.length == 0) return;
        int shift = Math.floorMod(steps, values.length);
        reverse(values, 0, values.length - 1);
        reverse(values, 0, shift - 1);
        reverse(values, shift, values.length - 1);
    }

    private static void reverse(int[] values, int left, int right) {
        while (left < right) {
            int temp = values[left];
            values[left++] = values[right];
            values[right--] = temp;
        }
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5};
        rotateRight(data, 2);
        System.out.println(Arrays.toString(data));
    }
}

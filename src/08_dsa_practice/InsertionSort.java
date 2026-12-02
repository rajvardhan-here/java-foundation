import java.util.Arrays;

public class InsertionSort {
    public static void sort(int[] values) {
        for (int i = 1; i < values.length; i++) {
            int key = values[i], j = i - 1;
            while (j >= 0 && values[j] > key) {
                values[j + 1] = values[j];
                j--;
            }
            values[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {5, 2, 4, 6, 1, 3};
        sort(data);
        System.out.println(Arrays.toString(data));
    }
}

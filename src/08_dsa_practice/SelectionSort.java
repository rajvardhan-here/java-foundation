import java.util.Arrays;

public class SelectionSort {
    public static void sort(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++)
                if (values[j] < values[minimum]) minimum = j;
            int temp = values[i];
            values[i] = values[minimum];
            values[minimum] = temp;
        }
    }

    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11};
        sort(data);
        System.out.println(Arrays.toString(data));
    }
}

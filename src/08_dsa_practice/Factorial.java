public class Factorial {
    public static long calculate(int number) {
        if (number < 0 || number > 20)
            throw new IllegalArgumentException("Number must be between 0 and 20");
        long result = 1;
        for (int i = 2; i <= number; i++) result *= i;
        return result;
    }

    public static void main(String[] args) {
        System.out.println(calculate(5));
    }
}

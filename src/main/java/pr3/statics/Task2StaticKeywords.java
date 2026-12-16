package pr3.statics;

public class Task2StaticKeywords {
    private int count = 7;

    public static void main(String[] args) {
        Task2StaticKeywords example = new Task2StaticKeywords();
        System.out.println("count = " + example.getCount() + ", 5! = " + factorial(5));
    }

    public int getCount() {
        return count;
    }

    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n от 0 до 20");
        }

        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}

package pr3.statics;

import java.util.Arrays;
import java.util.Random;

public class Task6StopWatch {
    public static void main(String[] args) {
        int[] numbers = new int[100_000];
        Random random = new Random(2026);

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(1_000_000);
        }

        StopWatch watch = new StopWatch();
        watch.start();
        selectionSort(numbers);
        watch.stop();

        System.out.printf(
                "Сортировка выбором 100000 элементов: %d мс%n",
                watch.getElapsedTime()
        );
        System.out.println(
                "Первые пять значений: " + Arrays.toString(Arrays.copyOf(numbers, 5))
        );
    }

    public static void selectionSort(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            int minimumIndex = i;

            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[minimumIndex]) {
                    minimumIndex = j;
                }
            }

            int temp = numbers[i];
            numbers[i] = numbers[minimumIndex];
            numbers[minimumIndex] = temp;
        }
    }
}

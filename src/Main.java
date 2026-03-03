import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] data = new int[10];

        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100);
        }

        System.out.println("Початковий масив: " + Arrays.toString(data));

        ArrayUtils.sort(data);
        System.out.println("Відсортований масив: " + Arrays.toString(data));

        int target = data[random.nextInt(data.length)];
        int index = ArrayUtils.binarySearch(data, target);

        System.out.println("Шукаємо число: " + target);
        if (index != -1) {
            System.out.println("Елемент знайдено за індексом: " + index);
        } else {
            System.out.println("Елемент не знайдено.");
        }
    }
}
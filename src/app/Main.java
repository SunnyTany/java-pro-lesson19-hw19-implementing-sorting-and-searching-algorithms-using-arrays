package app;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        // Creating an array and filling it with random numbers
        int[] data = new int[10];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100); // Числа від 0 до 99
        }

        System.out.println("Початковий масив: " + Arrays.toString(data));

        // Applying merge sort via the ArrayUtils class
        ArrayUtils.mergeSort(data);
        System.out.println("Відсортований масив: " + Arrays.toString(data));

        // Randomly select an item to search for
        int target = data[random.nextInt(data.length)];
        System.out.println("\nШукане значення: " + target);

        // Using binary search via the ArrayUtils class
        int index = ArrayUtils.binarySearch(data, target);
        if (index != -1) {
            System.out.println("Елемент знайдено за індексом: " + index);
        } else {
            System.out.println("Елемент не знайдено.");
        }
    }
}
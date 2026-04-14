import java.util.*;

public class SearchTiming {
    public static void main(String[] args) {
        int[] sizes = {1000, 10000, 1000000};
        Random random = new Random();

        System.out.printf("%-10s %-15s %-15s %-15s%n", "Size", "Sequential", "Binary", "Hashing");
        System.out.println("---------------------------------------------------------------");

        for (int size : sizes) {
            // Generate sorted array
            int[] sortedArray = generateSortedArray(size, size * 10, random);

            // Generate 1000 random search values
            int[] searchValues = generateSearchValues(1000, size * 10, random);

            // Measure time for sequential search
            long startSequential = System.nanoTime();
            for (int value : searchValues) {
                sequentialSearch(sortedArray, value);
            }
            long sequentialTime = (System.nanoTime() - startSequential) / 1_000;

            // Measure time for recursive binary search
            long startBinary = System.nanoTime();
            for (int value : searchValues) {
                binarySearch(sortedArray, value, 0, sortedArray.length - 1);
            }
            long binaryTime = (System.nanoTime() - startBinary) / 1_000;

            // Convert array to HashSet for fast lookup
            HashSet<Integer> hashSet = new HashSet<>();
            for (int num : sortedArray) {
                hashSet.add(num);
            }

            // Measure time for HashSet search
            long startHashing = System.nanoTime();
            for (int value : searchValues) {
                hashSet.contains(value); // O(1) average case lookup
            }
            long hashingTime = (System.nanoTime() - startHashing) / 1_000;

            // Print results
            System.out.printf("%-10d %-15d %-15d %-15d%n", size, sequentialTime, binaryTime, hashingTime);
        }
    }

    // Generates a sorted array with unique ascending values
    private static int[] generateSortedArray(int size, int range, Random random) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(range) + 1; // Ensure values are within range
        }
        Arrays.sort(array);
        return array;
    }

    // Generates an array of random search values
    private static int[] generateSearchValues(int count, int range, Random random) {
        int[] values = new int[count];
        for (int i = 0; i < count; i++) {
            values[i] = random.nextInt(range) + 1;
        }
        return values;
    }

    // Optimized Sequential Search for a sorted array
    private static boolean sequentialSearch(int[] array, int target) {
        for (int num : array) {
            if (num == target) return true;
            //if (num > target) return false; // Optimization for sorted arrays
        }
        return false;
    }

    // Recursive Binary Search
    private static boolean binarySearch(int[] array, int target, int left, int right) {
        if (left > right) return false;
        int mid = left + (right - left) / 2;
        if (array[mid] == target) return true;
        if (target> array[mid]) return binarySearch(array, target, mid + 1, right);
        return binarySearch(array, target, left, mid - 1);
    }
}

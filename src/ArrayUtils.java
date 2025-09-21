import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
//test commit
public class ArrayUtils {
    static final Scanner sc = new Scanner(System.in);
    private static final Random RAND = new Random();

    public static int[] fillArray() {
        System.out.print("How many numbers? ");
        int count = sc.nextInt();
        int[] n = new int[count];
        Random r = new Random();
        for (int i = 0; i < count; i++) {
            n[i] = r.nextInt(51) + 10;
        }
        return n;
    }

    public static void printList(int[] list) {
        System.out.println(Arrays.toString(list));
    }

    public static int linearSearch(int[] arr) {
        System.out.print("Enter a value to search for: ");
        int target = sc.nextInt();
        return linearSearchValue(arr, target);
    }
    public static int linearSearchValue(int[] arr, int target) {
        int steps = 0;
        for (int i = 0; i < arr.length; i++) {
            steps++;
            if (arr[i] == target) {
                System.out.println("Steps to find item: " + steps);
                System.out.println("Location (index): " + i);
                return i;
            }
        }
        System.out.println("Steps taken: " + steps + " (item not found)");
        return -1;
    }

    public static int smallestkth(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) {
            System.out.println("invalid input");
            return -1;
        }
        int steps = 0;
        int[] a = Arrays.copyOf(arr, arr.length);
        for (int i = 0; i < k; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++) {
                steps++;
                if (a[j] < a[minIdx]) minIdx = j;
            }
            int tmp = a[i]; a[i] = a[minIdx]; a[minIdx] = tmp;
        }
        System.out.println("Steps to find the " + k + "th smallest: " + steps);
        return a[k - 1];
    }
    public static int[][] generateLists() {
        int[] sizes = {10, 100, 1000, 10000, 100000};
        int[][] lists = new int[sizes.length][];
        for (int i = 0; i < sizes.length; i++) {
            lists[i] = new int[sizes[i]];
            for (int j = 0; j < sizes[i]; j++) {
                lists[i][j] = RAND.nextInt(51) + 10;
            }
        }
        return lists;
    }

    public static void benchmarkLists(int[][] lists) {
        System.out.println("\n--- Benchmark on 5 lists (sizes 10..100000) ---");
        for (int i = 0; i < lists.length; i++) {
            int[] arr = lists[i];
            int n = arr.length;

            int target = arr[RAND.nextInt(n)];
            int k = Math.max(1, n / 2);

            System.out.println("\nList " + (i + 1) + " (n=" + n + ")");

            int idx = linearSearchValue(arr, target);

            int kthVal = smallestkth(arr, k);
            System.out.println("smallestkth time:(k=" + k + ", value=" + kthVal + ")");
        }
    }
}


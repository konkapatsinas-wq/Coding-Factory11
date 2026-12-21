package review;

/**
 * Εστω ενας ταξινομημενος πινακας ακεραιων [1, 2, 4, 4, 4, 4, 6, 7, 8, 8, 8, 12, 12]
 * Να επιστρεφει το low & high index για ενα kye που δινεται ως ορισμα.
 * Αν το key ειναι το 8, τοτε πρει να επιστρεψει [7, 9] η user-friendly [8, 10]
 */
public class LowAndHighIndex {
    public static void main(String[] args) {
        int [] arr = {1, 2, 4, 4, 4, 6, 7, 8, 8, 8, 12, 12};
        int key = 8;

        int[] lowAndHighIndex = getLowAndHighIndex(arr, key);

        System.out.printf("Low index: %d, High index: %d/n", (lowAndHighIndex[0] + 1), lowAndHighIndex[1] + 1);

    }

    public static int[] getLowAndHighIndex(int[] arr, int key) {
        int low = -1;
        int high = -1;
        int pivot = 0;

        // Find low index
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                low = i;
                break;
            }
        }

        high = low;
        pivot = low + 1;

        while (pivot < arr.length && arr[pivot++] == key) {
            high++;
            pivot++;
        }

        return new int[]{low, high};
    }
}

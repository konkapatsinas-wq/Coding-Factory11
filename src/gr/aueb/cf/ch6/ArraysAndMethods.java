package gr.aueb.cf.ch6;

/**
 * Πως περναμε ως τυπικη παραμετρο σε μια
 * μεθοδο και πως καλουμε στην συνεχεια μια μεθοδο περνωντας πινακα
 * ως πραγνατικη παραμετρο
 */
public class ArraysAndMethods {
    public static void main(String[] args) {
        int[] arr = {1, 2, 7, 14, 71, 5, 100};

        printArray(arr);

        printArray(arr, 0, arr.length);
        printArray(arr, 1, 5);
        printArray(arr, 2, 3);
    }

    /**
     * prints the elements of an array
     *
     * @param arr   the input array to print.
     */
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + "");
        }
    }

    /**
     * Εκτυπωνει ενα slice του πινακα αρρ απο low εως high - 1
     * Το High ειναι excluive.
     * @param arr  the input array to print
     * @param low  the starting index.
     * @param high the ena  index (exclusive)
     */

    public static void printArray(int[] arr, int low, int high) {
        if (arr == null) return;
        if (low < 0 || high > arr.length) return;
        if (low > high) return;

        for (int i = low; i < high; i++) {
            System.out.print(arr[i]  + "");
        }
    }
}

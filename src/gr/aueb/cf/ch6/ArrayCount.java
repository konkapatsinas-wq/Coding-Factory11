package gr.aueb.cf.ch6;

/**
 * Μετραει το πληθος των εμφανισεων ενος
 * ακεραιου μεσα σε ενα πινακα
 */
public class ArrayCount {
    public static void main(String[] args) {

    }

    /**
     * Υπολογιζει το πληθος των εμφανησωεν ενος στοιχειου
     * ε ενα δοσμενο πινακα
     * @param arr  the input array
     * @param value  the value to count
     * @return      the count of accurrences of the value in the array
     *
     *               or -1 if the array is null
     */

    public static int getCount(int[] arr, int value) {
        if (arr == null) return -1;
        int count = 0;

        for (int num : arr) {
            if (num == value) {
                count++;
            }
        }
        return count;
    }
}

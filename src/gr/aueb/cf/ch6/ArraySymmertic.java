package gr.aueb.cf.ch6;
/**
 * Ενας πινακας ειναι συμμετρικος αν διαβαζεται το ιδιο
 * απο τα αριστερα προς τα δεξια και απο τα δεξια προς τα αριστερα
 * Φια παραδειγμα, ο πινακας {1, 2, 3, 2, 1} ειναι συμμερτρικος.
 * και ο πινακας {1, 2, 3, 3, 2, 1} ειναι συμμετρικος.
 */
public class ArraySymmertic {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1};
        int[] arr2 = {1, 2, 3, 3, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 5};

        System.out.println(isArraySymmetric(arr));
        System.out.println(isArraySymmetric(arr2));
        System.out.println(isArraySymmetric(arr3));

    }

    //Μεθοδος που ελεγχει αν ενας πινακας ειναι συμμετρικος

    public static boolean isArraySymmetric(int[] arr) {
        if (arr == null) return false;

        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            if (arr[i] != arr[j]) {
                return false;
            }
        }
        return true;
    }
}

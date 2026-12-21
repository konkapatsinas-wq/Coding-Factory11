package gr.aueb.cf.ch6;

/**
 * Reference copy is not safe
 */
public class ArrRefCopy {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        int[] arr2 = geteference(arr);

        arr2[0] = 99;
    }

    public static int[] geteference(int[] arr) {
        return arr;
    }
}

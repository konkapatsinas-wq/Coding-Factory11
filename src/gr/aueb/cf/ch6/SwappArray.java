package gr.aueb.cf.ch6;

/**
 * Swaps two ints arrays
 */
public class SwappArray {
    public static void main(String[] args) {
        int[] arr = {1, 50};

        System.out.println("before swap");
        System.out.println(arr[0] + " " + arr[1]);

        swap(arr);

        System.out.println("before swap");
        System.out.println(arr[0] + " " + arr[1]);
    }

    /**
     * Δεχεται πινακα δυο στοιχειων και το κανει swap
     *
     * @param arr   the input array
     */

    public static void swap(int[] arr) {
        if (arr == null || arr.length != 2) return;


        int tmp = arr[0];
        arr[0] = arr[1];
        arr[1] = tmp;
    }


}

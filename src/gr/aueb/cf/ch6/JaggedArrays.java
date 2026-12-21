package gr.aueb.cf.ch6;

/**
 * jagged arrays: 2D πινακες με διαφορετικη διασταση σε καθε γραμμη
 */
public class JaggedArrays {
    public static void main(String[] args) {
        int[][] arr = new int[3][];

        arr[0] = new int[] {1, 2, 3, 4, 5};
        arr[1] = new int[] {6, 7, 8};
        arr[2] = new int[] {9, 10, 11, 12, 13};

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        for (int[] rwo : arr) {
            for (int value : rwo){
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}

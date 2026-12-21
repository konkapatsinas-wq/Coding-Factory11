package review;

public class ShallowAndCopy {
    public static void main(String[] args) {

    }

    public static int[] deepCopy(int[] arr) {
        int[] destinatioArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinatioArr[i] = arr[i];
        }
        return destinatioArr;
    }


    /**
     * Shallow copy of an array of Strings it is safe
     * because Strings are immutable objects.
     * @param arr the source array
     * @return a shallow copy of the source array
     */

    public static String[] shallowCopy(String[] arr) {
        String[] destinationArr = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }

    /**
     * Shallow copy of a 2D array of integers.
     * @param arr the source array
     * @return a shallow copy of the source array
     */
    public static int[][] shallowCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = arr[i];
        }
        return destinationArr;
    }


    /**
     * Deep copy of a 2D array of integers.
     * @param arr the source array
     * @return a deep copy of the source array
     */
    public static int[][] deepCopy(int[][] arr) {
        int[][] destinationArr = new int[arr.length][];

        for (int i = 0; i < arr.length; i++) {
            destinationArr[i] = new int[arr[i].length];

            for (int j = 0; j < arr[i].length; j++) {
                destinationArr[i][j] = arr[i][j];
            }
        }
        return destinationArr;
    }
}


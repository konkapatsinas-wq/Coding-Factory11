package gr.aueb.cf.ch6;

/**
 * DEMO
 */
public class ArrayInt {
    public static void main(String[] args) {
        int[] arr1 = new int[5];
        int[] arr2 = {1, 2, 7, 14, 71, 5, 100};
        int[] arr3 = new int[] {4, 8, 7, 45, 67};

        arr1[0] = 2;
        arr1[1] = 3;
        arr1[2] = 4;
        arr1[3] = 5;
        arr1[4] = 6;

        System.out.println("arr1[0]" + arr1[0]);
        System.out.println("arr1[1] " + arr1[1]);
        System.out.println("arr1[2] " + arr1[2]);
        System.out.println("arr1[3] " + arr1[3]);
        System.out.println("arr1[4] " + arr1[4]);
        System.out.println("Array Length: " + arr1.length);
    }
}

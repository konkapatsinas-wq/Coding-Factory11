package gr.aueb.cf.ch6;

import java.awt.font.FontRenderContext;

/**
 * Βρισκει το ελαχιστο στοιχειο ενος πινακα
 */
public class ArrayMin {
    public static void main(String[] args) {
        int[] arr = {12, 2, 3};
        int minPosition = getMinPosition(arr);

        System.out.printf("Το min ειναι %d στη θεση %d", arr[minPosition], (minPosition + 1));
    }

    public static int getMinPosition(int[] arr) {
        int minPosition = 0;
        int minValue = arr[minPosition];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }

        return minPosition;
    }

    public static int getMinPositionV2(int[] arr){
        int minPosition = 0;
        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr [i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }

        return minPosition;
    }

    public static int getMaxPosition(int[] arr) {
        int maxPosition = 0;
        int maxValue = arr[maxPosition];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }
        return maxPosition;

    }

    public static int getMaxPositionV2(int[] arr){
        int maxPosition = 0;
        int maxValue = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr [i] < maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }

        return maxPosition;
    }

}

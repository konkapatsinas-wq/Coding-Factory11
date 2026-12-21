package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * Αναζητηση ενος στοιχειου σε ενα πινακα
 */
public class ArraySearch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int value = 0;
        int position = 0;

        System.out.println("Εισαγετε μια τιμη αναζητησεις");
        value = in.nextInt();

        position = getPosition(arr, value);

        if (position == -1) {
            System.out.println("Η τιμη δεν βρεθηκε");
        } else {
            System.out.println("Τιμη: " + arr[position] + "βρεθηκε στη θεση: " + (position + 1));

        }

    }

    public static int getPosition(int[] arr, int value) {
        if (arr == null) return -1;
        int positionToReturn = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                positionToReturn = 1;
                break;
            }
        }

        return positionToReturn;
    }


    public static int getPositionV2(int[] arr, int value, int position) {
        if (arr == null) return -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }

        return -1;

    }
}

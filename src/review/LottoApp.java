package review;

import java.io.File;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Διαβαζει απο τον χρηστη ενα αρχειο που περειεχει ακεραιους απο 1 εως 49 και
 * δημιουργει ολες τις αξαδες αριθμων για το παιχνιδι του ΛΟΤΤΤΟ
 *
 * Καφε εξαδα περανει υπο ελεγχο μιας σειρας απο φιλτρα που ελεγχουν
 * αν η εξαδα συμμορφωνεται με καποιουσ κανονες που εχουν τεθει απο τον χρηστη
 *
 * Οπως να μην περιεχει 3 η περισσοτερους ζυγους αριθμους
 * η 3 η περισσοτεροιυς μονους αριθμους
 * η να μην περεχει 3 η περισσοτερα συνεχομενους αριθμους
 * η 3 η περισσοτερους ιδιους ληγοντες
 * η να μην περεχει 3 η περισσοτερους αριθμους στην ιδια δεκαδα
 */
public class LottoApp {
    public static void main(String[] args) {
        final int LOTTO_SIZE = 6;
        final int MAX_NUMBER = 49;
        int[] inputNumbers = new int[MAX_NUMBER];
        int pivot = 0;
        int[] result = new int[49];
        int num = 0;
        int window;

        try (Scanner sc = new Scanner(new File("C/tmp/lotto-in-txt"));
             PrintStream ps = new PrintStream(new File("C/tmp/lotto-in-txt"))) {

             while ((num = sc.nextInt()) != -1 && (pivot <= MAX_NUMBER - 1))
                 inputNumbers[pivot++] = num;
    }

        int[] numbers = Arrays.copyOfRange(inputNumbers, 0, pivot);
        Arrays.sort(numbers);

        window = pivot - LOTTO_SIZE;
        for (int i = 0; i <= window; i++) {
            for (int j = i + 1; j <= window + 1; j++) {
                for (int k = j + 1; k <= window + 2; k++) {
                    for (int p = k + 1; p <= window + 3; p++) {
                        for (int l = p + 1; l <= window + 4; l++) {
                            for (int h = l + 1; h <= window + 5; h++) {
                                result[0] = numbers[i];
                                result[1] = numbers[j];
                                result[2] = numbers[k];
                                result[3] = numbers[p];
                                result[4] = numbers[l];
                                result[5] = numbers[h];
                            }
                        }
                    }
                }
            }
        }



        public static boolean evenCounter(int[] arr, int threshold) {
            int evenCounter = 0;

            for (int num : arr) {
                if (num %)
            }
        }
}

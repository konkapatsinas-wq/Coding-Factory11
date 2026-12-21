package gr.aueb.cf.ch7;

/**
 * Δινεται ενας πινακας με τα υψη κεριων.(π.χ. {3, 2, 1, 3})
 * Μετρηστε ποσα κερια εχουν το μεγιστο υψος.
 *
 * Για παραδειγμα εισοδος: [4, 4, 1, 3]
 * Εξοδος: 2 (υπαρχουν δυο κερια με υψος 4, το μεγιστο υψος ειναι 4)
 */
public class Candles {
    public static void main(String[] args) {
        int[] candles = {3, 3, 1, 3, 4, 5, 4, 3};
        System.out.println(candlesCount(candles));
    }

    public static int candlesCount(int[] candles) {
        int maxHeight = candles[0];
        int count = 0;

        for (int i = 1; i < candles.length; i++) {
            if (candles[i] > maxHeight) {
                maxHeight = candles[i];
            }
        }

        for (int height : candles) {
            if (height == maxHeight) count++;
        }
        return count;
    }
}

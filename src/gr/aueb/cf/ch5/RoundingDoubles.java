package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγει εκταση τεμαχιου με
 * 6 δεκαδικα ψηφια και υπολογιζςει τη στροφφυλοποιημενη εκταση στα 2 δεκαδικα ψηφια
 */
public class RoundingDoubles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double area = 0.0;
        double roundedArea = 0.0;
        double truncatedArea = 0.0;

        System.out.println("Εισαγετε την εκταση με 6 δεκαδικα ψηφια");
        area = sc.nextDouble();

        roundedArea = Math.round(area * 100) / 100.0;
        truncatedArea = (int) (area * 100) / 100.0;

        System.out.printf("Αρχικη εκταση: %.6f\n", area);
        System.out.printf("Rounded ektash: %.2f\n", roundedArea);
        System.out.printf("TruncatedArea: %2f\n", truncatedArea);
    }
}

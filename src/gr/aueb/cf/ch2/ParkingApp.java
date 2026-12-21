package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Σε ενα χωρο σταθμευσεις η 1η κοστιζει 2 ευρω {200 λεπτα}
 * και καθε επιπλεον ωρα κοστιζει 1.50 {150 λεπτα}
 *
 * Ο χρηστης εισαγει τον αριθμο των ωρων που σταθμευσε και το
 * προγραμμα επιστρεφει το συνολικο κοστος.
 *
 *  Αν για παραδειγμα ο χρηστης εισαγει 6 ωρεςσ, τοτε το
 *  συνολικο κοστος ειναι 9 ευρω και 50 λεπτα
 */
public class ParkingApp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int inputHours = 0;
        int euros = 0;
        int cents =0;
        int totalCostInCents = 0;
        final int FIRST_HOUR_PRICE = 200;
        final int EACH_ADDITIONAL_HOURS_COST = 150;
        final int CENTS_PER_EURO = 100;

        // Data input
        System.out.println("Εισαγετε ωρες σταθμευσης");
        inputHours = in.nextInt();

        // Process
        totalCostInCents = FIRST_HOUR_PRICE + (inputHours - 1) * EACH_ADDITIONAL_HOURS_COST;
        euros = totalCostInCents / CENTS_PER_EURO;
        cents = totalCostInCents % CENTS_PER_EURO;

        // Εκτυπωσει αποτελεσματων
        System.out.printf("Συνολικο κοστος σταθμευσης: %δ ευρω και %d λεπτα\n", euros, cents);
    }

}

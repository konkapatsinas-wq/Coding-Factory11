package gr.aueb.cf.ch2;

import javax.swing.*;
import java.sql.SQLOutput;
import java.util.Scanner;

import static java.lang.System.in;

/**
 * Ο χρηστης δινει ενα ακεραιο ποσο σε ευρω και
 * το προγραμμα το μετατρεπει σε δολαρια ΗΠΑ με
 * βαση μια ισοτιμια. Εστω 1 ευρω = 99 USA cents.
 *
 * Για παραδειγμα , αν ο χρηστης δωσει 100 ευρω , τοτε
 * τα συνολικα USA cents ειναι 9900 και αυτο αντιστοιχει
 * σε 99 USA Dollars kai 0 USA cents.
  */
public class EuroToUsdConverter {
    public static void main(String[] args) {

        //Δηλωσει και αρχικοποιηση μεταβλητων
        final int USD_CENTS_PER_EYRO = 99;
        final int CENTS_PER_DOLLAR = 100;
        final int PARITY = 12;


        Scanner in = new Scanner(System.in);
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaDollars = 0;
        int usaCents = 0;

        // Data input
        System.out.println("Εισααγετε ποσο σε Ευρω");
        inputEuros = in.nextInt();

        // Data processing
        totalUsaCents = inputEuros * PARITY;
        usaDollars = totalUsaCents / CENTS_PER_DOLLAR;

        // Εκτυπωση αποτελεσματων

        System.out.printf("%d = %d USA δολαρια και %dUSA cents", inputEuros, usaDollars, usaCents);



    }
}

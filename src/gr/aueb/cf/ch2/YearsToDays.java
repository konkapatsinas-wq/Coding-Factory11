package gr.aueb.cf.ch2;

import java.util.Scanner;

/** Ο Χρηστης εισαγει την ηλικια του σε ετη {εστω ακεραιους}
 * και το προγραμμα επιστρεφει την ηλικια του σε ημερες, οπου
 * θεωρουμε οτι 1 ετος ειναι = 365 ημερες.
 */
public class YearsToDays {
    public static void main(String[] args) {


        // Δηλωση και αρχικοποιηση μεταβλητων

        Scanner in = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEARS = 365;

        // Data input
        System.out.println("Εισαγετε την ηλικιας σε ετη");
        inputAgeInYears = in.nextInt();


        // Procces
        ageInDays = inputAgeInYears * DAYS_IN_YEARS;

        // Εκτυπωση των αποτελεσματων
        System.out.printf("Ηλικια σε ετη=%d, Ηλικια σε ημερες=%d\n, inputAgeInYears, ageInDays");

    }
}

package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Η {@link BankApp} παρεχει μια μονο υπηρεσια
 * την υπηρεσια καταθεσης
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("Εισαγετε ποσο καταθεσης:");
            amount = sc.nextDouble();

            deposit(amount);
            System.out.println("Η καταθεση ολοκληρωθηκε. Το νεο υπολοιπο ειναι: " + balance);
        } catch (Exception e) {
            System.out.println("Η καταθεση απετυχε");
        }
    }


    /**
     * Καταθετει ενα ποσο στο θπολοιπο του λογαριασμου
     * @param amount     το ποσο που καταθετει. πρεπει να ειναι θετικος αριθμος
     * @throws Exception   Αν το ποσο ειναι ακεραιο, δημιουργειται μια εξαιρεση
     */
    public static void deposit(double amount) throws Exception {          // checked exception
        try {
            if (amount < 0) throw new Exception("Το ποσο δεν μπορει να ειναι αρνητικο");
            balance += amount;
        } catch (Exception e) {
            System.err.println("Σφαλμα: " + e.getMessage());    // logging
            throw e;         // rethrow
        }
    }
}

package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Εμφανιζει ενα μενου επιλογων στον χρηστη
 * μεχρι ο χρηστης να επιλεξει 5 (εξοδοσ)
 */
public class DoMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("επιλεξε μια απο τις παρακατω επιλογες:");
            System.out.println("1. Εισαγωγη προιοντος");
            System.out.println("2. Ενημερωση προιοντος");
            System.out.println("3 Διαγραφει προιοντος ");
            System.out.println("Αναζητηση προιοντος");
            System.out.println("εξοδος");
            choice = sc.nextInt();
        } while (choice != 5);

        System.out.println("Ευχαριστουμε για την επιλογη χρησης του αππ!");
    }


    }


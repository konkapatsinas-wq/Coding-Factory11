package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Εμφανιζει εινα μενου επιλογων στον χρηστη
 * και του ζηταει μια επιλογη και αναλογα
 * με την επιλογη δινουμε feedback.
 */
public class SwitchApp {
    public static void main(String[] args) {

        final int EXIT = 5;
        Scanner in = new Scanner(System.in);
        int choice = 0;

        while (true) {
            System.out.println("Προβολη προφιλ");
            System.out.println(" Επεξεργασια προφιλ");
            System.out.println("Ρυθμισεις");
            System.out.println("Βοηθεια");
            System.out.println("Εξοδος");

            choice = in.nextInt();
            switch (choice) {
                case 1:
                System.out.println("προβολη προφιλ");
                break;
                case 2:
                    System.out.println("επεξεργασια πρροφιλ");
                    break;
                case 3:
                    System.out.println("ρυθμισεις");
                    break;
                case 4:
                    System.out.println("βοηθεια");
                    break;
                default:
                    System.out.println("Μη εγκυρη επιλογη");
                    break;
            }


            }
    }
}

package gr.aueb.cf.ch3;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

/**
 * Υλοποιει ενα μενου με επιλογες
 * και πολλαπλα if - else if -else
 */
public class MultipleIfApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (true) {
            System.out.println("Προβολη προφιλ");
            System.out.println(" Επεξεργασια προφιλ");
            System.out.println("Ρυθμισεις");
            System.out.println("Βοηθεια");
            System.out.println("Εξοδος");

            choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("επιλεξατε εξοδος");
                break;
            }
            if (choice < 1 || choice > 5) {
                System.out.println("Μη εγκυρη τιμη");
                continue;
            }

            if (choice == 1) {
                System.out.println("προβολη προφιλ");
            } else if (choice == 2) {
                System.out.println("επεξεργασια προφιλ");
            } else if (choice == 3) {
                System.out.println("ρυθμισεις");
            } else { // if (choice == 4) {
                System.out.println("βοηθεια");
            }
        }
    }
}

package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγη εναν ακεραιο που συμβολιζει
 * θερμοκρασια. αν η θερμοκρασια ειναι <0 η οχι
 * και αποθηκευει το αποτελεσμα σε μια μεταβλητη
 * boolean εστω isTempBelowZero
 */
public class TemperatureApp {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        System.out.println("Εισαγετε τη θερμοκρασια (ακεραια τιμη)");
        temperature = in.nextInt();

        isTempBelowZero = temperature <0;

        System.out.println(" Η θερμοκρασια ειναι κατω απ[ο το μηδεν:" + isTempBelowZero);


    }
}

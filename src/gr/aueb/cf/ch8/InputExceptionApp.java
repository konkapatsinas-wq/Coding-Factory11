package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το {@link java.util.InputMismatchException} δημιουργειται οταν η εισοδος
 * δεν ταιριαζει με τον αναμενομενο τυπο. Για παραδειγμα, αν ζητησουμε απο τον χρηστη
 * να εισαγει εναν ακεραιο και ο χρηστης εισαγει ενα string που δεν ειναι
 */
public class InputExceptionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;

        System.out.println("Εισαγετε εναν ακεραιο αριθμο: ");

        if (!sc.hasNextInt()) {        // state check στον scanner
            System.out.println("Σφαλμα: Η εισοδος δεν ειναι εκυρο ακεραιος αριθμος");
            return;      // Τερματιζουμε το προγραμμα αν η εισοδος δεν ειναι εγκυρη
        }

        num = sc.nextInt();

        System.out.println("Ο αριθμος που εισαγατε ειναι: " + num);
    }
}

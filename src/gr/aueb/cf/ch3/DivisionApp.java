package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Ο χρηστςη εισαγει αριθμητη και παρανομαστη
 *  για να εκτελεσει μια διαιρεση.
 *  Αν ο παρανομαστης ειναι 0 δεν μπορει να εκτελετει
 *  η διαιρεση και ο χρηστης πρεπει να αβει καταλληλο
 *  μηνυμα και νατου δοθει η ευκαιρια να ξαναπροσπαθησει
 */
public class DivisionApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numerator = 0;
        int denominator = 0;
        int result = 0;

        while (true) {

            System.out.print("Εισαγετε τον αριθμητη");
            numerator = sc.nextInt();

            if (numerator == 0) {
                System.out.println("Εξοδος απο τον παρανομαστη");
                break;
            }

            System.out.println("Εισαγετε τον παρανομαστη");
            denominator = sc.nextInt();

            if (denominator == 0) {
                System.out.println("Ο παρανομαστης δεν πρεπει να ειναι 0. προσπαθηστε ξανα");
                continue;
            }

            // Process data
            result = numerator / denominator;
            System.out.printf("Το αποτελεσμα της διαιρεσης %d / %d = %d\n", numerator, denominator, result);

            }

        }
    }


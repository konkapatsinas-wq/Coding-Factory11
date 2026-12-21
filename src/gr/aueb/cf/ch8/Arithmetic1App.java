package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το προγραμμα ζηταει απο τον χρηστη να εισαγει δυο ακεραιους και στη συνεχεια
 * εκτελει τη διαιρεση του πρωτου με το δευτερο. Αν ο
 * τοτε αποτυγχανη η διαιρεση και δημιουργειται ενα {@link Arith}
 *
 */
public class Arithmetic1App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισαγετε δυο ακεραιους");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        result = num1 / num2;

        System.out.println("Το αποτελεσμα ειναι: " + result);
    }
}

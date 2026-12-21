package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Exception handling me state checking
 * Το προγραμμα ζηταει απο τον χρητση  να εισαγει δυο ακεραιους και στη συνεχεια
 * εκτελει τη διαιρεση του πρψτου με τον δευτερο. Κανουμε state checking για
 * να αποφυγουμε το ArithmeticException
 */
public class Arithmetic3App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισαγετε συο ακεραιους");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        if (num2 == 0) {
            System.out.println("Σφαλμα: Δεν μπορει να γινει διαιρεση με το μηδεν ");
        } else  {
            result = num1 / num2;
            System.out.println("Το αποτελεσμα: " + result);

        }
    }
}

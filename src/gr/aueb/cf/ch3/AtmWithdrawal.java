package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρηστης να εισαγει ενα ποσο για αναληψει
 * πολλαπλασιο του 20 και το προγραμμα να αφερει το ποσο απο το
 * υπολοιπο του λογαριασμου ελεγχοντας πρωτον οταν το ποσο ειναι 0 "εξοδος"
 * δευτερωνοταν  το ποσο ειναι αρνητικο δεν επιτρεπεται αναληψη και 3 οταν το ποσο
 * δεν ειναι πολλαπσασιο του 20 δεν επιτρεπαιτε αναληψη 4 οταν το ποσο υπερβαινει το υπολοιπο παλι δεν επιτρεπαιτε
 * αναληψη
 */
public class AtmWithdrawal {
    public static void main(String[] args) {
        final int EXIT = 0;
        final int EURO20 = 20;
        Scanner sc = new Scanner(System.in);
        int balance = 500;
        int amount = 0;

        while (true) {
            System.out.printf("Εισαγετε ποσο αναληψης (Πολλαπλασιο του %d), %d για εξοδο", EURO20, EXIT);
            amount = sc.nextInt();

            if (amount == EXIT) {
                System.out.println("Επιλεξατε την εξοδο");
                break;
            }

            if (amount < 0) {
                System.out.println("Το μηνυμα πρεπει να ειναι θετικο");
                continue;
            }

            if (amount % EURO20 != 0) {
                System.out.println("Το ποσο πρεπει να ειναι πολλαπλασιο του 20");
                continue;
            }

            if (amount > balance) {
                System.out.println("Ανεπαρεκες υπολοιπο");
                continue;
            }

            balance -= amount;
            System.out.printf("Αναληψη %d ευρω (%d χαρτονομισματα)\n", amount, amount / EURO20, EURO20);

        }

        System.out.printf("Το υπολοιπο ειναι: %d\u20AC");
    }
}

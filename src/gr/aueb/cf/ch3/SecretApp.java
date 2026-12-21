package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγει ακεραιους προσπαθωντας να μαντεψει
 * ενα μυστικο ακεραιο.
 */
public class SecretApp {
    public static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;

        System.out.println("Προσπαθηστε να μαντεωετε τον μυστικο ακεραιο");
        guess = sc.nextInt();

        if (guess == SECRET) {
            System.out.println("Συγχαρητηρια! μαντεψατε σωστα,");
        } else {
            System.out.println("Η επιλογη ηταν λαθος");
        }


        }

    }


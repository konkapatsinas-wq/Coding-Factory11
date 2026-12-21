package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υοπολογιζει το παραγοντικο του n! = 1 * 2  * 3 *...* n
 * οπου το n ειναι ακεραιος και το εισαγει ο χρηστης.
 *
 * 5! = 1 * 2 * 3 * 4 * 5 =120
 */
public class FactorialApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n = 0;
        int i = 1;
        int result = 0;

        System.out.printf("Εισαγετε to n");
        n = in.nextInt();

        while (i <= n) {
            result *= 1;
            i++;
        }

        System.out.printf("%d! = %d\n", n, result);
    }
}

package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογιζει με την χρηση μεθοδου το
 * παραγοντικο του n! = 1 * 2 * 3... * n
 */
public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = 0;
        int result  = 0;

        System.out.println("Εισαγετε ενα θετικο ακεραιο");
        n = input.nextInt();

        result = facto(n);

        System.out.println("Το παραγοντικο του "+ n +" ειναι: " + result);
    }

    public static int facto(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}

package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγει τις τρεισ πλευρες του τριγωνου
 * και το προγραμμα αποφασιζει αν το τριγωνο ειναι αρθογωνιο
 */
public class RightTriangle {
    public static void main(String[] args) {
        final double EPSILON = 0.000005;
        Scanner input = new Scanner(System.in);
        double a = 0;
        double b = 0;
        double c = 0;
        boolean isRight = false;

        System.out.printf("Εισαγετε τις τρει πλευρες του τριγωνου" +
                "(ξεκινωντας απο την υποτινουσα)");
        a = input.nextDouble();
        b = input.nextDouble();
        c = input.nextDouble();

        isRight = Math.abs(a * a - b * b - c * c) < EPSILON;

        System.out.printf("Το τριγωνο ειναι ορθογωνιο: " + isRight);


    }
}

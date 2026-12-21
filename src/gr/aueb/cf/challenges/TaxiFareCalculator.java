package gr.aueb.cf.challenges;

import java.util.Scanner;

public class TaxiFareCalculator {
    public static void main(String[] args) {
        final int BASE_FARE = 300;
        final int TAXI_RATE = 74;
        Scanner sc = new Scanner(System.in);
        int km = 0;
        int totalcents = 0;
        int euros = 0;
        int cents = 0;

        System.out.println("Δωσε αποσταση σε χιλιομετρα: ");
        km = sc.nextInt();

        totalcents = BASE_FARE + (km * TAXI_RATE);
        euros = totalcents / 100;
        cents = totalcents % 100;

        System.out.println("Κοστος: " + euros + " ευρω και" + cents + "λεπτα");
    }
}

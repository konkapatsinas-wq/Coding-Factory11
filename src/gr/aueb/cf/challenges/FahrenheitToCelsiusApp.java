package gr.aueb.cf.challenges;

import java.util.Scanner;

public class FahrenheitToCelsiusApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fahrenheit = 0;
        int celsius = 0;

        System.out.println("Εισαγετε τους βαθμους fahrenheit: ");
        fahrenheit = sc.nextInt();
        celsius = 5 * (fahrenheit - 32) / 9;

        System.out.printf("Η θερμοκρασια σε celsius ειναι: %d\n", celsius);
    }
}

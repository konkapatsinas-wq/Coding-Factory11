package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογιζει τη δυναμη του base^power με μεθοδο.
 */
public class PowerApp {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 0;

        System.out.println("Εισαγετε την βασηκαι την δυναμη");
        base = sc.nextInt();
        power = sc.nextInt();

        result  = powerBase(base,  power);

        System.out.printf("%d^%d = %d\n", base, power, result);

    }

    public static int powerBase (int a, int b) {
        int result = 1;

        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }
}

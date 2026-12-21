package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγει το bae kai power και
 * το προγραμμα υπολογιζει και εκτυπονη το
 *bae^power
 *  Για παραδειγμα 2^10=1024
 */
public class PowerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;

        System.out.println("Εισαγετε την βαση και την δυναμη");
        base = sc.nextInt();
        power = sc.nextInt();

        for (int i = 1; i <= power; i++); {

            result *= base;
        }

        System.out.printf("%d^%d = %d\n", base, power,result);
    }
}

package gr.aueb.cf.ch3;


import java.util.Scanner;

/**
 * Υπολογιζει το base power. Ο χρηστης εισαγει
 * το base και το power καιτ το προγραμμα υπολογιζει
 * το base power και ektypvnei to apotelesma
 */
public class PowerApp {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        System.out.println("Εισαγετε το power");
        power = in.nextInt();
        base = in.nextInt();


        while (i <= power) {
            result *= base;
            i++;
        }


        System.out.printf("&d^%d");
        }

    }


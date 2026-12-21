package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρηστης εισαγει ενα ακεραιο
 * και το προγραμμα υπολογιζει το απολυτο
 * του ακεραιου. το απολυτο ενος ακεραιου ειναι παντα θετικος
 * για παραδειγμα το απολυτο του -5 ειναι 5 ενω
 * το απολυτο του 5 ειναι 5
 */
public class AbsApp {
    public static void main(String[] args) {
        Scanner nc = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.print("Εισαγετε ενα ακεραιο");
        num = nc.nextInt();

        abs = num >= 0 ? num : -num;

        System.out.println("Το απολυτο του " + num + " ειναι: " + abs);
    }
}

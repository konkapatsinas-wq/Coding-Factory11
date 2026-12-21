package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Τριαδικος τελεστης για τον υπολογισμο
 * του μικροτερου μεταξθ δθο ακεραιων.
 */
public class TernaryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int num1 = 0;
         int num2 = 0;
         int min = 0;

        System.out.println("εισαγετε δυο ακεραιους");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        min = (num1 < num2) ? num1 : num2;

        System.out.printf(" Ο μικροτερος μεταξυ %d και %d ςειναι ο %d", num1, num2, min);
    }
}

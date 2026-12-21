package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Χειριζεται το ArithmeticException
 * με τη χρηση try-catch
 */
public class Arithmetic2App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        try {
            System.out.println("Εισαγετε δυο ακεραιους:");
            num1 = sc.nextInt();
            num2 = sc.nextInt();

            result = num1 / num2;

            System.out.println("Το αποτελεσμα ειναι: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Σφαλμα: Δεν μπορει να γινει διαιρεση με το μηδεν");
        }
    }
}

package gr.aueb.cf.ch2;


import java.util.Scanner;

/**
 * Ο χρηστης εισαγει δυο ακεραιους απο το stdin (keyboard)
 * Και υπολογιζει το αθροισμα και το εκτυπωνει.
 */
public class AddScannerApp {

    public static void main(String[] args) {

        //Δηλωσει και Αρχικοποιηση μεταβλητων
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        // Input
        System.out.println("Εισαγετε δυο ακεραιους");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        // Procces - Επεξεργασια εποτελεσματων
        sum = num1 + num2;

        // Εκτυπωνει αποτλεσματα
        System.out.printf("Το αθροισμα των %d και %d ειναι %d\n", num1, num2, sum);


    }
}


package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Απλος υπολογιστεισ τσεπης που εμφανιζει τις βασικες
 * πραξεισ προσθεση αφαιρεση πολλαπασιασμο διαιρεση και
 * mod. Ο χρηστης επιλεγει στη συνεχεια δινει τιμες
 * εισοδου και λαμβανει το αποτελεσμα μεσα σε while
 * μεχρι να δωσει εξοδο
 */
public class CalculatorApp {
    public static void main(String[] args) {
        final int EXIT = 0;
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        int result = 0;
        int num1 = 0;
        int num2 = 0;

        while (true) {
            printMenu();
            choice = sc.nextInt();

            if (choice == EXIT) {
                System.out.println("Εξοδος");
                break;
            }
            if (!isChoiceValid(choice)) {
                System.out.println("Η επιλογη πρεπει να ειναι μεταξυ 1 - 5.");
                continue;
            }

            System.out.println("Εισαγετε 2 ακεραιους");
            num1 = sc.nextInt();
            num2 = sc.nextInt();

            result = getResultOnChoice(choice, num1, num2);
            System.out.println("Το αποτελεσμα ειναι: " + result);

        }
    }
    public static void printMenu() {
    System.out.println("επιλεξε μια απο τις παρακατω επιλογες:");
    System.out.println("1. Προσθεση");
    System.out.println("2. Αφαιρεση");
    System.out.println("3 Πολλαπλασιασμος ");
    System.out.println("Διαιρεση");
    System.out.println("Υπολοιπο διαιρεσης");
    System.out.println("εξοδος");
}

    public static boolean isChoiceValid(int choice) {
        return choice >= 1 && choice <= 5;
    }

    public static int getResultOnChoice(int choice, int num1, int num2) {
            return switch (choice) {
                case 1 -> add(num1, num2);
                case 2 -> subtract(num1, num2);
                case 3 -> multiply(num1, num2);
                case 4 -> divide(num1, num2);
                case 5 -> modulo(num1, num2);
                default -> 0;
            };
        }

    public static int add(int a, int b) {
         return a + b;
        }

    public static int subtract(int a, int b) {
         return a - b;
        }

    public static int multiply(int a, int b) {
          return a * b;
        }

    public static int divide(int a, int b) {
            if (b == 0){
                return 0;
            }
            return a / b;
        }
        public static int modulo(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a % b;
        }
}




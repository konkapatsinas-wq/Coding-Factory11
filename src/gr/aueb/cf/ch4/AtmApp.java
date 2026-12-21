package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 *  Ειναι demo ενος bank ATM. Εμφανιζει εναμενου επιλογων
 *  Αναλαψη,Καταθεση, και το προγραμμα
 *  υλοποιει την επιλογη και δινει το feedback στον χρρηστη.
 */
public class AtmApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int balance = 0;
        int choice =0;
        int amount = 0;

        while (true) {
            System.out.println("/n--- ATM MENU ---");
            System.out.println("1. Αναληψη");
            System.out.println("2. καταθεση");
            System.out.println("3. εξοδος");
            System.out.println("επιλογη");

            choice = sc.nextInt();

            if (choice==3) {
                System.out.println("Εξοδος...");
                break;
            }

            switch (choice) {
                case   1:
                    System.out.println("Εισαγετε ποσο αναληψης");
                    amount = sc.nextInt();

                    if (amount <=0) {
                        System.out.println("Το ποσο πεπει βνα ειναι θετικο");
                        continue;
                    }
                    if (amount > balance) {
                        System.out.println("Ανεπαρκης υπολοιπο");
                        continue;
                    }

                    balance -= amount;
                    System.out.println("Νεο υπολοιπο: " + balance);
                    break;
                case 2:
                    System.out.println("Εισαγετε ποσο καταθεσης");
                    amount = sc.nextInt();

                    if (amount <= 0){
                        System.out.println("Το ποσο καταθεσης πρεπει να ειναι θετικος");
                        continue;
                    }

                    balance += amount;
                    System.out.println("Νεο  υπολοιπο: " + balance);
                    break;
                default:
                    System.out.println("λαθος επιλογη");
                    break;
            }
        }

        System.out.println("Ευχαριστουμε που χρησιμοποιησατε την εφαρμογη");

    }
}

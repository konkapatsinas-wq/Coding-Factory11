package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρητσης εισαγει την τιμη ενος προιοντος και το ποσοστοσο εκπτωσεις
 * και το προγραμμα υπολογιζει την τελικη
 *
 *    price >= 0
 *    discount >= 0 && discount <= 100
 */
public class DiscountApp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int price = 0;
        int discount = 0;
        int finalPrice = 0;



        while (true) {

            System.out.println("Δωση τη ν τιμη του προιoντος");
            price = in.nextInt();

            if (price == 0) {
                System.out.println("Εξοδος απο το προγραμμα");
                break;
            }


            if (price < 0) {
                System.out.println("Η τιμη δεν μπορει να ειναι αρνητικη");
                continue;
            }

            System.out.println("Εισαγετε το ποσοστο εκτπωσεις");
            discount = in.nextInt();

            if (discount < 0 || discount > 100) {
                System.out.println("Η εκπτωση πρεπει να ειναι μεταξυ 0-100");
                continue;
            }

            finalPrice = price * (100 - discount) / 100;
            System.out.println("Η τελικη ειναι: " + finalPrice);
        }
        System.out.println("Ευχαριστουμε που χρησιμοποιησατε το προγραμμα");


    }
    }


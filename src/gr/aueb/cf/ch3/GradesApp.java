package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Ο ρηστης εισαγει το αθροισμα τον βαθμων σε
 *  καποια μαθηματα καθως και το πληθος των μαθηματων
 *  και το  προγραμμα υοπολογιζει τον μεσο ορο
 *  και στη συνεχει με βαση τον μεσο ορο δινει στον χρητση
 *  το ακολουθω feedback:  9-10 ριστα 7-8 πολυ καλα
 *  5-6 καλα, <5 αποτυχια. Υποθετουμε οτι οι βαμθμοι ειναι στην
 *  κλιμακα 0-10
 *
 *  data rules
 *  το αθροισμα των βαθμων δεν μπορει να ειναι αρνητικο
 *  το πληθος των μαθηματων δεν μπορει να ειναι αρνητικο η μηδεν
 *
 *  rule invariant
 *   ο μεσος οροσ πρεπει να ειναι μεταξυ 0-10
 */
public class GradesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grades = 0;
        int subject = 0;
        int avg = 0;

        while (true) {

            System.out.print("βαλε το αθροισμα τον βαθμων");
            grades = sc.nextInt();

            if (grades <= -1 || grades > 20) {
                System.out.println("Δεν μπορει το αθροισμα να ειναι 0<= 20>");
                continue;
            }
            System.out.print("βαλε τον αριθμο των μαθηματων");
            subject = sc.nextInt();
            if (subject <= 0 ) {
                System.out.println("δεν γινετε να ειναι μικροτερο = του 0");
                continue;
            }
            avg = grades / subject;

            if (avg > 10) {
                System.out.println("ο μεσος ορος πρεπει να ειναι μεαγαλυτερος απο το 0" + "και μικροτερος ισος απο 10");
                continue;
            }
            if (avg >= 9) {
                System.out.println("αριστα");
            } else if (avg >= 7) {
                System.out.println("πολυ καλα");
            } else if (avg >= 5) {
                System.out.println("καλα");
            } else {
                System.out.println("Αποτυχια");
            }
        }


        }
    }

package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Μετραει το πληθος των θετικων ακεραιων
 *  που δινει ο χρηστης. Σταματει οταν
 *  ο χρηστης δωσει αρνητικο ακεραιο {σεντεινελ}
 */
public class PositivesApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int positivesCount = 0;

        System.out.println("Εισαγετε ενα ακεραιο {αρνητικος για εξοδο}");
        num = sc.nextInt();


        while (num >= 0) {
            positivesCount++;
            System.out.println("Εισαγετε ενα ακεραιο {αρνητικος για εξοδο}");
            num = sc.nextInt();
        }

        System.out.printf("Το πληθος τον θετικων ειναι: " + positivesCount);
    }
}

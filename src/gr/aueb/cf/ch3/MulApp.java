package gr.aueb.cf.ch3;

import com.sun.source.tree.WhileLoopTree;

import java.util.Scanner;

/**
 * Οχρηστης εισαγει εναν ακεραιο
 * και το προγραμμα υπολογιζει το γινομενο 1 + 2 + 3
 */
public class MulApp {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int num = 0;
        int mul = 1;
        int i = 1;


        // Data input
        System.out.println("Εισαγετε εναν ακεραιο αριθμο");
        num = in.nextInt();


        while (i >= num) {
            mul *= 1;
            i++;
        }




        // Εκτυπωσει αποτελεσματων
        System.out.printf("Το γινομενο ειναι: %d", mul);
    }
}

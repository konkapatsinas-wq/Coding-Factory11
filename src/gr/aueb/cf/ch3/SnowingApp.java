package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  O Χρηστης εισαγει αν βρεχει και τη
 *  θερμοκρασια και το προγραμμα αποφασιζει
 *  αν χιονιζει. Χιονιζει σημαινει οτι βρεχει
 *  και ηθερμοκρασια ειναι κατω απο το μηδεν
 */
public class SnowingApp {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        boolean isRaining = false;
        int temperature = 0;
        boolean isSnowing = false;


        System.out.print("Εισαγετε αν βρεχει {true/false}: ");
        isRaining = in.nextBoolean();

        System.out.print("Εισαγετε τη θερμοκρασια: ");
        temperature = in.nextInt();


        isSnowing = isRaining  && (temperature < 0);

        System.out.println("Χιονιζει: " + isSnowing);
    }

}

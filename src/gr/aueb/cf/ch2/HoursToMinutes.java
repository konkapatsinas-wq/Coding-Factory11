package gr.aueb.cf.ch2;


import java.util.Scanner;

/**Ο χρητσης εισαγει εναν ακαιραιο που αντιστοιχει
 * σε ωρες {hours}. Το προγραμμα μετατρεπει σε λεπτα
 * και τα δευτερολεπτα {seconds}
 */

public class HoursToMinutes {

    //Δηλωσει και αρχικοποιηση μεταβλητων
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final int MINUTES_PER_HOUR = 60;
        final int SECONDS_PER_MINUTES =  60 * 60;
        int inputHours = 0;
        int minutes = 0;
        int seconds = 0;

        // Data input

        System.out.println("Εισαγετε τoν αριθμο των ωρων");
        inputHours = in.nextInt();

        // Procces
        minutes = inputHours * MINUTES_PER_HOUR;
        seconds = inputHours * SECONDS_PER_MINUTES;
    }
}

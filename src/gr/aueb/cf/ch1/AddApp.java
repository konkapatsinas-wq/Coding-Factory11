package gr.aueb.cf.ch1;


/**
 * Προσθετει δυο ακεραιουσ και εκτυπωνει
 * ο αποτελεσμα
 */
public class AddApp {
    public static void main(String[] args) {

        // Δηλβσει και αρχικοποιηση μεταβλητων
        int num1 = 5;
        int num2 = 10;
        int result = 0;

        // Εντολες επεξεργασιας δεδομενων
        result = num1 + num2;

        //Εκτυπωσει αποτελεσματος
        System.out.println("Το αποτελσμα ειναι: " + result);
        System.out.printf("Το αποτελεσμα ειναι %d\n", result);

    }
}

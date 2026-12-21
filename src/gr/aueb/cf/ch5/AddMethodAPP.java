package gr.aueb.cf.ch5;

/**
 * υΠΟΛΟΓΙΕΙ ΤΟ ΑΘΡΟΙΣΜΑ 2 ΑΚΕΡΑΙΩΝ ΜΕ ΤΗ ΧΡΗΣΗ
 * ΜΕΘΟΔΟΥ.
 */
public class AddMethodAPP {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = 0;

        sum =add(a, b);
        System.out.printf("Το αθροισμα ειναι: " + sum);

    }

    public static int add(int a, int b) {
        return a + b;
    }
}








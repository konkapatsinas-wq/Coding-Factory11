package gr.aueb.cf.ch5;

/**
 * Οριζει τις μεθοδους isEven και isOdd για
 * τον ελεγχο ενος ακεραιου αν ειναι αρτιος
 * η περιττος
 */
public class EverOrOddApp {
    public static void main(String[] args) {
        int num1 = 10;
        boolean isEven = false;

        isEven = isEven(num1);

        System.out.println(isEven);

    }

    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    public static boolean isOdd(int a) {
        return !isEven(a);
    }
}

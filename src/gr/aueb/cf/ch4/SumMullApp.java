package gr.aueb.cf.ch4;

/**
 * Υπολογιζει το αθροισμα και το γινομενο
 * των 10 πρωτων ακεραιων
 */
public class SumMullApp {
    public static void main(String[] args) {

        int sum = 0;
        int mul = 0;

        for (int i = 1; i <= 10; i++) {
            sum += i;
            mul += i;
        }
        System.out.println("Το αθροισμα ειναι: " + sum);
        System.out.println("το γινομενο ειναι: " + mul);
    }
}

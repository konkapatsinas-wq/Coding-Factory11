package gr.aueb.cf.ch6;

/**
 * Traveerse an array. Επισκεψη σε καθε στοιχειο του
 * πινακα και εκτυπωση
 */
public class ArrayTraverse {
    public static void main(String[] args) {
        int[] scores = {10, 20, 30, 40, 50};

        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i] + "");
        }

        // enhanced for
        for (int num : scores) {
            System.out.print(num + "");
        }
    }
}

package gr.aueb.cf.ch7;

/**
 * Δημιουργηστε μια μεθοδο να παιρνει ως εισοδο ενα string
 * και ενα char και να επιστρεφει το πληθος των εμφανισεων
 * του char μεσα στο string.
 */
public class LetterCount {
    public static void main(String[] args) {

    }

    /**
     * calculates the number of occurrences of the letter in a string
     * @param s   the string to search.
     * @param letter   the letter to count.
     * @return         the number of occerrences of the letter in the string
     */

    public static int getLetterCount(String s, char letter) {

        if (s == null) return -1;

        int count = 0;

        for (int i =0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                count++;
            }
        }
        return count;
    }
}

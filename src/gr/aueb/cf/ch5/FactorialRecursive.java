package gr.aueb.cf.ch5;

/**
 * Θα υπολογιζοθμε το παραγοντικο του n αλλα με αναδρομκο τροπο
 *
 */
public class FactorialRecursive {
    public static void main(String[] args) {
        int n = 5;
        int result = 0;

        result = facto(n);
        
    }

    public static int facto(int n) {
        if (n <= 1) return 1;
        return n * facto(n-1);
    }
}

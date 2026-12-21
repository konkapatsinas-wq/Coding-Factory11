package gr.aueb.cf.ch5;

/**
 * Οριζει μια μεθοδο void swap(int a, int b) n
 * οποια εχειστοχο να ανταλλαζει αμοιβαια τις
 * τιμες των α, β, δηλαδη α->β και β->α
 */
public class SwapApp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("Πριν το swap: a = %d, d = %d\n", a, b);

        swap(a, b);

        System.out.printf("Μετα το swap: a = %d, b = %d\n", a, b);
    }

    public static void swap(int a, int b) {
        int tmp = a;
        a = b;
        b =tmp;
    }
}

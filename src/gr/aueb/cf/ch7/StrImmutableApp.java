package gr.aueb.cf.ch7;

/**
 * Θα δειξει σε νεα θεσει στο heap, ενω το
 * παλιο sting μενει χωρις αναφορα (reference) και θα διαγραφει απο το
 * garbage collector
 *
 * Επομενος, τα Strings ειναι Immutable (αμεταβλητα)
 */
public class StrImmutableApp {
    public static void main(String[] args) {
        String s1 = "Coding Factory";
        s1 = "Coding Factory";
    }
}

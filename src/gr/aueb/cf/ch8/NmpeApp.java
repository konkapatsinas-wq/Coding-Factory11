package gr.aueb.cf.ch8;

/**
 * Χειριζεται το NullPointException
 */
public class NmpeApp {
    public static void main(String[] args) {
        String s;

        s = getHelloOrNull();

        if (s == null) {
            System.out.println("Η μεταβλητη s ειναι null");
        } else {
            System.out.println(s.length());
        }
    }
    public static String getHelloOrNull() {
        return null;
    }
}

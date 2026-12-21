package gr.aueb.cf.ch7;

/**
 * Δοθεντος ενος string. Μετατρεπει σε κεφαλαια πεζα εναλλαξ.
 * Παραδειγμα: "coding factory" --> "CoDiNg FaCtOrY"
 *
 * Character wrapper class -> character.inLetter()
 */
public class UpperAndLowerCase {
    public static void main(String[] args) {
        String inputStr = "Coding Factory";
        

    }

    public static String getUpperAndLowerCase(String inputStr) {
        char ch;
        int letterIndex = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < inputStr.length(); i++) {
            ch = inputStr.charAt(i);
            if (Character.isLetter(ch)) {
                ch = letterIndex % 2 == 0
                        ? Character.toUpperCase(ch)
                        : Character.toLowerCase(ch);
                letterIndex++;
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}

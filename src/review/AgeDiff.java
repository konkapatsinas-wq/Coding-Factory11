package review;

/**
 * Εστω ενας πινακας ακεραιων  που περιεχει ηλικιες ατομων σε ετη
 * και εστω age ειναι η ηλικια ενος ατομου.
 *
 * Γραψτε μια μεθοδο που επιστρεφει την ηλικιακη διαφορα του ατομου απο
 * ττη μεγιστη ηλικια του πινακα
 */
public class AgeDiff {
    public static void main(String[] args) {
        int[] ages = {12, 15, 18, 20, 25, 30, 35, 40};
        int age = 25;

        int ageDiff = getAgeDiff(ages, age);

        System.out.printf("Η ηλικιακη διαφορα του ατομου απο την μεγιστη ηλικια ειναι: %d", ageDiff);
    }


    /**
     * Υπολογιζει την διαφορα μεταξυ της ηλικιας του ατομου και της μεγιστης ηλικιας του πινακα
     * @param ages Πινακας ακεραιων που περιεχει ηλικιες ατομων σε ετη
     * @param age Η ηλικια ενος ατομου
     * @return Η διαφορα μεταξυ της ηλικιας του ατομου και της μεγιστης ηλικιας του πινακα
     */
    public static int getAgeDiff(int[] ages, int age) {
        int maxAge = ages[0];

        for (int a : ages) {
            if (a > maxAge) {
                maxAge = a;
            }
        }

        return maxAge - age;
    }

}

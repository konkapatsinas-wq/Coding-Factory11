package gr.aueb.cf.ch7;

/**
 * String equals and compare operations
 * In java we use .equals() για ισοτητα.
 */
public class StrEqualsAndCompare {
    public static void main(String[] args) {
        String s1 = "coding factory";
        String s2 = "coding factory";

        System.out.println(s1 == s2);     //ισοτητα δεικτων
        System.out.println(s1.equals(s2));  //ισοτητα περιεχομενου

        String s3 = new String("coding factory");
        System.out.println(s1 == s3);      // false
        System.out.println(s1.equals(s3)); //  true

        System.out.println(s1.equalsIgnoreCase(s2));   //true


        // compareTo()  method

        if (s1.compareTo(s2) > 2) {
            System.out.println("s1 > s2");
        } else if (s1.compareTo(s2) < 0) {
            System.out.println("s1 < s2");
        } else {         // if (s1.compareTo(2) == 0)
            System.out.println("s1 == s2");
        }
    }
}

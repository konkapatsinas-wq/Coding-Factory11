package gr.aueb.cf.ch7;

import java.util.Scanner;

/**
 * String input/output operations
 */
public class Str10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = "";
        String str2 = "";

        System.out.println("Εισαγετε δυο strings");
        str1 = sc.next();       //reads until the firt whitespace (whitespace, tab, newline)
        str2 = sc.nextLine();     // reads until
    }
}

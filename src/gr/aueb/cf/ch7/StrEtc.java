package gr.aueb.cf.ch7;

import jdk.dynalink.support.SimpleRelinkableCallSite;

import java.util.Locale;

public class StrEtc {
    public static void main(String[] args) {

        //split a string into an array strings

        String s = "Athens Uni of Eco and business";
        String[] lexemes;

        lexemes = s.split(" +");

        for (String lexeme : lexemes) {
            System.out.println(lexeme);
        }

        // Concatenate strings
        String s1 = "coding";
        String s2 = "factory";
        String s3 = s1 + s2;
        String s4 = s1.concat(" ").concat(s2);   // chaining

        //Replace
        String s5 = s.replace(" ", "_");
        String s6 = s5.replaceAll(" +", "_");

        // Format
        char row = 'A';
        int col = 12;
        String seat = String.format("%d%d", row, col);


        //Trim
        String s7 = "   Coding Factory   ";
        String s8 = s7.trim();

        //To lower/Upper case
        String s9 = "Coding Factory";
        String s10 = "coding factory";

        //Normalize
        boolean areEqualIgnoreCase = s9.toUpperCase().equals(s10.toUpperCase());   // equalsIgnoreCase
    }
}

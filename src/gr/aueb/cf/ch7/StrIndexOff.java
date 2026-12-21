package gr.aueb.cf.ch7;

import javax.sound.midi.Soundbank;

/**
 * Επιστρεφει την πωτη θεση εμφανιζεισ ενος χαρακτηρα
 */
public class StrIndexOff {
    public static void main(String[] args) {
        String s = "Coding Factory";

        int positionOding = s.indexOf("x");
        System.out.println("The inex of 'o' is: " + positionOding);


        int positionofLasto = s.lastIndexOf("o");
        System.out.println("The inex of 'o' is: " + positionofLasto);

        String filename = "hello.txt";
        String extension = filename.substring(filename.lastIndexOf(".") + 1);
        System.out.println("The extension is: " + extension);
        String filenameWithoutExtension = filename.substring(0, filename.lastIndexOf("."));
        System.out.println("The filename without extension is: " + filenameWithoutExtension);
        char ch = s.charAt(0);
        System.out.println("The first character is: " + ch);
    }
}

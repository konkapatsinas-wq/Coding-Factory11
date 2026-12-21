package gr.aueb.cf.ch7;

import java.sql.SQLSyntaxErrorException;
import java.util.Scanner;

public class StrTypeCast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String lexeme = "";
        int num = 0;

        System.out.println("Εισαγετε εναν ακεραιο αριθμο: ");
        lexeme = sc.nextLine();
        num = Integer.parseInt(lexeme);

        System.out.println("Ο αριθμος που εισαγατε ειναι: " + num);
    }
}

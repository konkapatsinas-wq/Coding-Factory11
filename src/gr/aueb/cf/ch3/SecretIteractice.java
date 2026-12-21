package gr.aueb.cf.ch3;

import java.util.Scanner;

public class SecretIteractice {
    public static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;
        while (true) {
            System.out.println("Guess a number (int):");
            guess = sc.nextInt();

            if (guess == SECRET)
            {
                System.out.println("Συγχαρητηρια μαντεψατε σωστα.");
                break;
            } else {
                System.out.println("Wrong guess! Try again!");


            }
        }
    }
}
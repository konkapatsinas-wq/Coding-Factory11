package gr.aueb.cf.challenges;

import java.util.Scanner;

public class DateApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = 0;
        int month = 0;
        int year = 0;
        int formatedYear = 0;

        System.out.println("Εισαγετε την ημερα(day), τον μηνα(month), τον χρονο(year): ");
        day = sc.nextInt();
        month = sc.nextInt();
        year = sc.nextInt();
        formatedYear = year % 100;

        System.out.printf("%02d/%02d/%02d\n", day, month, year);
    }
}

package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Λαμβανει ενα βαθμο (ιντ) και εμφανιζει
 * καταλληλο μηνυμα (feedback)
 */
public class SwitchFallThrough {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int grade = 0;

        System.out.println("Δωσε ενα βαθμο (1-10)");
        grade = sc.nextInt();

        switch (grade) {
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("αποτυχια");
                break;
            case 5:
            case 6:
                System.out.println("καλως");
                break;
            case 7:
            case 8:
                System.out.println("λιαν καλως");
                break;
            case 9:
            case 10:
                System.out.println("Αριστα");
                break;
            default:
                System.out.println("Μη εγκυρη αριθμος");
                break;

        }

        switch (grade) {
            case 1, 2, 3, 4 -> System.out.println("αποτυχια");
            case  5, 6 -> System.out.println("καλως");
            case  7, 8 -> System.out.println("λιαν καλως");
            case   9, 10 -> System.out.println("Αριστα");
            default -> System.out.println("Μη εγκυρος βαθμος");

        }
    }
}

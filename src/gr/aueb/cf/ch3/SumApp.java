package gr.aueb.cf.ch3;

import java.util.Scanner;

//
public class SumApp {
    public static void main(String[] args) {


        //Δηλωσει και αρχικοποιηση μεταβλητων
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int sum = 0;
        int i = 1;


        // Data input
        System.out.println("Εισαγετε ενα ακεραιο για να υπολογισετε το αθροισμα");
        num = sc.nextInt();


        // Process
        while (i <= num) {
            sum += i;
            i++;
       }

        System.out.println("Αθροισμα ειναι: " + sum);
    }
}

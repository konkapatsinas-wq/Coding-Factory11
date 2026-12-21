package gr.aueb.cf.ch7;

/**
 *
 *
 * Για παραδειγμα ο αριθμος 153 ειναι ενας Armstrong αριθμος, επειδη
 * 1^3 + 5^3 + 3^3 = 153
 */
public class Armstrong {
    public static void main(String[] args) {
        int number = 153;
        System.out.println(number + "is armstrong: " + isArmstrong(number));
    }

    public static boolean isArmstrong(int num) {
        int numberOfDigits = 0;
        int temp = 0;
        int digit = 0;
        int sum = 0;

        temp = num;
        while(true) {
            numberOfDigits++;
            temp /= 10;   // temp = temp / 10
            if (temp == 0) {
                break;
            }
        }

        temp = num;
        while (true) {
            digit = num % 10;          // get the last digit
            sum += (int) Math.pow(digit, numberOfDigits);   //add the raised to the po
            num /= 10;                  // remove the last digit
            if (num == 0) {
                break;
            }
        }

        return sum == num;
    }
}

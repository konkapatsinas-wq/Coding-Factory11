package gr.aueb.cf.ch5;

/**
 * Demo gia floating point numbers
 */
public class Expression {

    public static void main(String[] args) {
        final double PI = 3.14;
        int myInt = 0;
        float myFloat = 10.5f;
        double myDouble = 10.5;
        double result = 0.0;

        result = myInt + myFloat + myDouble;

        System.out.println("result = " + result);
        System.out.printf("Formatted Result = %.2f\n", result);

        System.out.printf("PI: %.5e", PI);

    }
}

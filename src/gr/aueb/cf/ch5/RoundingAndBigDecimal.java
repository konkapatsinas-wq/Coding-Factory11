package gr.aueb.cf.ch5;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Demo of using and rounding with bigdecimal
 */
public class RoundingAndBigDecimal {
    public static void main(String[] args) {
        BigDecimal bigDecimal1 = new BigDecimal("7.245678");
        BigDecimal bigDecimal2 = new BigDecimal("5.56");
        BigDecimal result = BigDecimal.ZERO;

        result = bigDecimal1.divide(bigDecimal2, 2, RoundingMode.HALF_UP);

        System.out.println("To αποτελεσμα ειναι: " + result);

    }
}

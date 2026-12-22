package gr.aueb.cf.ch13.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PaymentsUtil {

    private PaymentsUtil() {

    }


    /**
     * Rounds a BigDecimal value to the specified number of decimal places HALF_UP rounding mode
     * @param value  the Big Decimal value to be rounded
     * @param decimalPlaces   the number of decimal places to round to.
     * @return            the rounded BigDecimal value if value is not null, BigDecimal.ZERO otherwise
     */
    public static BigDecimal round(BigDecimal value, int decimalPlaces) {
        if (value == null) return BigDecimal.ZERO;
        return value.setScale(decimalPlaces, RoundingMode.HALF_UP);
    }

    public static BigDecimal diff(BigDecimal a, BigDecimal b, int decimalPlaces) {
        if (a == null || b == null) return BigDecimal.ZERO;
        return b.subtract(a).setScale(decimalPlaces, RoundingMode.HALF_UP);
    }
}

package be.vdab;

import java.math.BigDecimal;
import java.util.Arrays;

class Statistiek {
    static BigDecimal getGemiddelde(BigDecimal[] decimals) {
        if (decimals.length < 1)
            throw new IllegalArgumentException("Array is empty.");
        return Arrays.stream(decimals).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(decimals.length));
    }
}

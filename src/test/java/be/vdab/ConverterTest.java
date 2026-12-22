package be.vdab;

import static org.assertj.core.api.Assertions.assertThat;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class ConverterTest {
    @Test
    @DisplayName("One inch is 2,54cm")
    void eenInchIs2Komma54Centimeter() {
        assertThat(new Converter().inchesToCentimeters(BigDecimal.ONE)).isEqualByComparingTo("2.54");
    }

    @Test
    @DisplayName("200 inch is 508cm")
    void tweehonderInchesIs508Centimeter() {
        assertThat(new Converter().inchesToCentimeters(BigDecimal.valueOf(200))).isEqualByComparingTo("508");
    }
}

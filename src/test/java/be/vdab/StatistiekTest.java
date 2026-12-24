package be.vdab;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;


class StatistiekTest {

    @Test
    @DisplayName("Het gemiddelde van 0 en 10 is 5.")
    void hetGemiddeldeVan0En10Is5() {
        var arr = new BigDecimal[]{BigDecimal.ZERO, BigDecimal.TEN};
        assertThat(Statistiek.getGemiddelde(arr)).isEqualByComparingTo(BigDecimal.valueOf(5));
    }

    @Test
    @DisplayName("Het gemiddelde van 50 is 50.")
    void hetGemiddeldeVan50Is50() {
        var arr = new BigDecimal[]{BigDecimal.valueOf(50)};
        assertThat(Statistiek.getGemiddelde(arr)).isEqualByComparingTo(BigDecimal.valueOf(50));
    }

    @Test
    @DisplayName("Een array met een null is ongeldig.")
    void eenArrayMetEenNullIsOngeldig() {
        assertThatNullPointerException().isThrownBy(() -> Statistiek.getGemiddelde(new BigDecimal[1]));
    }


    @Test
    @DisplayName("Een lege array is ongeldig.")
    void eenLegeArrayIsOngeldig() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                Statistiek.getGemiddelde(new BigDecimal[0]));
    }

    @Test
    @DisplayName("Een null-waarde is ongeldig.")
    void eenNullWaardeIsOngeldig() {
        assertThatNullPointerException().isThrownBy(() ->
                Statistiek.getGemiddelde(null));
    }

}
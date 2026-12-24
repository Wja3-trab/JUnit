package be.vdab;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RekeningnummerTest {

    @ParameterizedTest
    @ValueSource(strings = {"BE72091012240116", "BE68539007547034",
            "BE02063588295840", "BE98068123456750"})
    void isCorrect(String nummer) {
        new Rekeningnummer(nummer);
    }

    @ParameterizedTest
    @ValueSource(strings = {"BE720910122401160", "BE7209101224011",
            "NL72091012240116", "BEX209101224011", "BE01091012240116",
            "BE99091012240116", "BE72091012240115", ""})
    void isVerkeerd(String nummer) {
        assertThatIllegalArgumentException().isThrownBy(() -> new Rekeningnummer(nummer));
    }

    @Test
    @DisplayName("Een rekening mag niet null zijn.")
    void eenRekeningMagNietNullZijn() {
        assertThatNullPointerException().isThrownBy(() -> new Rekeningnummer(null));
    }

    @Test
    @DisplayName("Rekening.toString() geeft een string weer van iban.")
    void toStringGeeftEenStringWeerVanIban() {
        var iban = "BE72091012240116";
        assertThat(new Rekeningnummer(iban)).hasToString(iban);
    }
}
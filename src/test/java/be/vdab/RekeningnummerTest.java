package be.vdab;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RekeningnummerTest {
    @Test
    @DisplayName("Het rekeningnummer moet 16 tekens bevatten.")
    void hetNummerBevat16Tekens() {
        new Rekeningnummer("BE72091012240116");
    }

    @Test
    @DisplayName("Het rekeningnummer moet beginnen met BE.")
    void hetNummerMoetBeginnenMetBE() {
        new Rekeningnummer("BE72091012240116");
    }

    @Test
    @DisplayName("Het rekeningnummer is te lang.")
    void hetNummerMagNietLangerZijnDan16Tekens() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("BE720910122401165"));
    }

    @Test
    @DisplayName("Het rekeningnummer is te kort.")
    void hetNummerMagNietKorterZijnDan16Tekens() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("BE7209101224011"));
    }

    @Test
    @DisplayName("Het rekeningnummer mag niet beginnen met NL.")
    void hetRekeningNummerMagNietBeginnenMetNL() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("NL72091012240116"));
    }

    @Test
    @DisplayName("Tekens na BE moeten cijfers zijn.")
    void tekensNaBEMoetenCijfersZijn() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("BE720910s2240116"));
    }

    @Test
    @DisplayName("Een 02 als controle getal is geldig.")
    void een02AlsControleGetalIsGeldig() {
        new Rekeningnummer("BE02063588295840");
    }

    @Test
    @DisplayName("Een 98 als controle getal is geldig.")
    void een98AlsControleGetalIsGeldig() {
        new Rekeningnummer("BE98068123456750");
    }

    @Test
    @DisplayName("Een te klein controle getal is niet geldig")
    void eenTeKleinControleGetalIsNietGeldig() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("BE01091012240116"));
    }

    @Test
    @DisplayName("Een te groot controle getal is niet geldig")
    void eenTeGrootControleGetalIsNietGeldig() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("BE99091012240116"));
    }

    @Test
    @DisplayName("Het nummer modulo 97 is gelijk aan 1.")
    void hetNummerModulo97IsGelijkAan1() {
        new Rekeningnummer("BE72091012240116");
    }

    @Test
    @DisplayName("De rest is niet gelijk aan 1")
    void deRestIsNietGelijkAan1() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer("BE72091012240115"));
    }

    @Test
    @DisplayName("Een null-waarde is niet geldig.")
    void eenNullWaardeIsNietGeldig() {
        assertThatNullPointerException().isThrownBy(() ->
                new Rekeningnummer(null));
    }

    @Test
    @DisplayName("Een lege waarde is niet geldig.")
    void eenLegeWaardeIsNietGeldig() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                new Rekeningnummer(""));
    }

    @Test
    @DisplayName("Rekening.toString() geeft een string weer van iban.")
    void toStringGeeftEenStringWeerVanIban() {
        var iban = "BE72091012240116";
        assertThat(new Rekeningnummer(iban)).hasToString(iban);
    }
}
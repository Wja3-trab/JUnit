package be.vdab;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

class RekeningTest {
    private Rekening rekening;

    @BeforeEach()
    void beforeEach() {
        rekening = new Rekening();
    }

    @Test
    @DisplayName("Nieuwe rekening moet een saldo hebben van 0")
    void nieuweRekeningMoetEenSaldoHebbenVan0() {
        assertThat(rekening.getSaldo()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("Nadat je €10 stort is het saldo 10")
    void nadatJe10EuroStortIsHetSaldo10() {
        rekening.stort(BigDecimal.TEN);
        assertThat(rekening.getSaldo()).isEqualByComparingTo(BigDecimal.TEN);
    }

    @Test
    @DisplayName("Nadat je €10 en €1 stort is het saldo 11")
    void nadatJe10EuroEn1EuroStortIsHetSaldo11() {
        rekening.stort(BigDecimal.TEN);
        rekening.stort(BigDecimal.ONE);
        assertThat(rekening.getSaldo()).isEqualByComparingTo("11");
    }

    @Test
    @DisplayName("Het gestorte bedrag mag niet 0 zijn")
    void hetGestorteBedragMagNiet0Zijn() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                rekening.stort(BigDecimal.ZERO));
    }

    @Test
    @DisplayName("Het gestorte bedrag mag niet negatief zijn")
    void hetGestorteBedragMagNietNegatiefZijn() {
        assertThatIllegalArgumentException().isThrownBy(() ->
                rekening.stort(BigDecimal.valueOf(-1)));
    }

    @Test
    @DisplayName("Het bedrag mag niet null zijn")
    void hetBedragMagNietNullZijn() {
        assertThatNullPointerException().isThrownBy(() ->
                rekening.stort(null));
    }

    @Test
    @DisplayName("Je mag niet meer afhalen dan dat er op de rekening staat")
    void jeMagNietMeerAfhalenDanDatErOpDeRekeningStaat() {
        assertThatExceptionOfType(NotEnoughMoneyException.class).isThrownBy(() ->
                rekening.afhalen(BigDecimal.TEN));
    }

    @Test
    @DisplayName("Krijg een lijst met alle stortingen.")
    void krijgEenLijstMetAlleStortingen() {
        rekening.stort(BigDecimal.TEN);
        rekening.stort(BigDecimal.ONE);
        assertThat(rekening.getStortingen()).containsExactly(BigDecimal.TEN, BigDecimal.ONE);
    }

    @Test
    @DisplayName("Krijg een gesorteerde lijst.")
    void krijgEenGesorteerdeLijst() {
        rekening.stort(BigDecimal.TEN);
        rekening.stort(BigDecimal.ONE);
        assertThat(rekening.getStortingenGesorteerd()).isSorted().containsExactly(BigDecimal.ONE, BigDecimal.TEN);
    }
}
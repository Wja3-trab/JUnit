package be.vdab;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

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
    void nadatJe€10StortIsHetSaldo10() {
        rekening.stort(BigDecimal.TEN);
        assertThat(rekening.getSaldo()).isEqualByComparingTo(BigDecimal.TEN);
    }

    @Test
    @DisplayName("Nadat je €10 en €1 stort is het saldo 11")
    void nadatJe€10En€1StortIsHetSaldo11() {
        rekening.stort(BigDecimal.TEN);
        rekening.stort(BigDecimal.ONE);
        assertThat(rekening.getSaldo()).isEqualByComparingTo("11");
    }
}
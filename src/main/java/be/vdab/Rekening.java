package be.vdab;

import java.math.BigDecimal;

class Rekening {
    private BigDecimal saldo = BigDecimal.ZERO;

    void stort(BigDecimal bedrag) {
        if (bedrag.compareTo(BigDecimal.ZERO) < 1)
            throw new IllegalArgumentException("Bedrag moet positief zijn.");
        this.saldo = saldo.add(bedrag);
    }

    void afhalen(BigDecimal bedrag) {
        if (bedrag.compareTo(saldo) > 0)
            throw new NotEnoughMoneyException("Niet voldoende saldo.");
        this.saldo = saldo.subtract(bedrag);
    }

    BigDecimal getSaldo() {
        return saldo;
    }
}

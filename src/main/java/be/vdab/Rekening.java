package be.vdab;

import java.math.BigDecimal;

class Rekening {
    private BigDecimal saldo = BigDecimal.ZERO;

    void stort(BigDecimal bedrag) {
        this.saldo = saldo.add(bedrag.abs());
    }

    BigDecimal getSaldo() {
        return saldo;
    }
}

package be.vdab;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

class Rekening {
    //    private BigDecimal saldo = BigDecimal.ZERO;
    private final ArrayList<BigDecimal> saldo = new ArrayList<>();

    void stort(BigDecimal bedrag) {
        if (bedrag.compareTo(BigDecimal.ZERO) < 1)
            throw new IllegalArgumentException("Bedrag moet positief zijn.");
        saldo.add(bedrag);
    }

    void afhalen(BigDecimal bedrag) {
        if (bedrag.compareTo(getSaldo()) > 0)
            throw new NotEnoughMoneyException("Niet voldoende saldo.");
        saldo.add(bedrag.negate());
    }

    List<BigDecimal> getStortingen() {
        return saldo;
    }

    List<BigDecimal> getStortingenGesorteerd() {
        return saldo.stream().sorted().toList();
    }

    BigDecimal getSaldo() {
        return saldo.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

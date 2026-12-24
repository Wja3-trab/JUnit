package be.vdab;

import java.math.BigDecimal;
import java.math.BigInteger;

class Rekeningnummer {
    private final String nummer;

    Rekeningnummer(String nummer) {
        checkLength(nummer);
        checkCountry(nummer);
        checkOnlyNumbersAfterBE(nummer);
        checkControleGetal(nummer);
        checkNumberMod97(nummer);
        this.nummer = nummer;
    }

    public String toString() {
        return nummer;
    }

    private void checkLength(String nummer) {
        if (nummer.length() != 16)
            throw new IllegalArgumentException("Nummer moet 16 tekens bevatten.");
    }

    private void checkCountry(String nummer) {
        if (!nummer.startsWith("BE"))
            throw new IllegalArgumentException("Nummer moet beginnen met BE.");
    }

    private void checkOnlyNumbersAfterBE(String nummer) {
        if (!nummer.matches("BE\\d{14}"))
            throw new IllegalArgumentException("Na BE mogen er enkel cijfers komen.");
    }

    private void checkControleGetal(String nummer) {
        var cg = new BigDecimal(nummer.substring(2, 4));
        if (BigDecimal.TWO.compareTo(cg) > 0 || BigDecimal.valueOf(98).compareTo(cg) < 0)
            throw new IllegalArgumentException("Een geldig controle getal is van 2 t.e.m. 98.");
    }

    private void checkNumberMod97(String nummer) {
        var cg = nummer.substring(2, 4);
        var waarde = new BigInteger(nummer.substring(4) + 1114 + cg).mod(new BigInteger("97"));
        if (!waarde.equals(BigInteger.ONE))
            throw new IllegalArgumentException("De rest moet gelijk zijn aan 1.");
    }
}

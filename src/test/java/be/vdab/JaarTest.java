package be.vdab;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class JaarTest {
    @Test
    void eenJaarDeelbaarDoor400MoetEenSchrikkelJaarZijn() {
        assertThat(new Jaar(2000).isSchrikkelJaar()).isTrue();
    }

    @Test
    void eenJaarDeelbaarDoor100MagGeenSchrikkelJaarZijn() {
        assertThat(new Jaar(2100).isSchrikkelJaar()).isFalse();
    }

    @Test
    void eenJaarDeelbaarDoor4MoetEenSchrikkelJaarZijn() {
        assertThat(new Jaar(2004).isSchrikkelJaar()).isTrue();
    }

    @Test
    void eenJaarNietDeelbaarDoor4MagGeenSchrikkelJaarZijn() {
        assertThat(new Jaar(2025).isSchrikkelJaar()).isFalse();
    }

    @Test
    void toStringGeeftHetJaarAlsTekst() {
        assertThat(new Jaar(2026)).hasToString("2026");
    }

    @Test
    void tweeJaartallenMetDezelfdeWaardeZijnGelijk() {
        assertThat(new Jaar(2015)).isEqualTo(new Jaar(2015));
    }

    @Test
    void tweeJaartallenMetVerschillendeWaardenZijnNietGelijk() {
        assertThat(new Jaar(2021)).isNotEqualTo(new Jaar(2026));
    }

    @Test
    void tweeGelijkeJaartallenMoetenDezelfdeHashcodeHebben() {
        assertThat(new Jaar(2026)).hasSameHashCodeAs(new Jaar(2026));
    }
}

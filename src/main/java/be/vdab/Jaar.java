package be.vdab;

class Jaar {
    private final int jaar;

    Jaar(int jaar) {
        this.jaar = jaar;
    }

    boolean isSchrikkelJaar() {
        return jaar % 400 == 0 || (jaar % 100 != 0 && jaar % 4 == 0);
    }

    public String toString() {
        return String.valueOf(jaar);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof Jaar j)) return false;
        return jaar == j.jaar;
    }

    @Override
    public int hashCode() {
        return jaar;
    }
}

package be.vdab;

class Jaar {
    private final int jaar;

    Jaar(int jaar) {
        this.jaar = jaar;
    }

    boolean isSchrikkelJaar() {
        return jaar % 400 == 0 || (jaar % 100 != 0 && jaar % 4 == 0);
    }

    int getJaar() {
        return jaar;
    }

    public String toString() {
        return String.valueOf(jaar);
    }
}

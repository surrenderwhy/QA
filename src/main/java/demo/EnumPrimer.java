package demo;

public enum EnumPrimer {
    // 100, 150 и 200 передаются в конструктор
    BIG(100), HUGE(150), OVERWHELMING(200);

    private final int ml;

    EnumPrimer(int ml) {
        this.ml = ml;
    }

    public int getMl() {
        return ml;
    }
}

package app.enums.zombie;

public enum ZombieStatTier {
    TIER_1("1"),
    TIER_2("2"),
    TIER_3("3"),
    TIER_4("4")
    ;
    private final String tierValue;

    ZombieStatTier(String tierValue) {
        this.tierValue = tierValue;
    }

    public String getTierValue() {
        return tierValue;
    }
}

package app.enums.commands;

public enum TravelLogCommands implements Commands{

    // TODO: Implement commands.

    ;
    private final String pattern;

    TravelLogCommands(String pattern) {
        this.pattern = pattern;
    }

    @Override
    // >>> getting pattern to match it with regex
    public String getPattern() {
        return pattern;
    }
}

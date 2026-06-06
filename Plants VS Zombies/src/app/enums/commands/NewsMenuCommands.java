package app.enums.commands;

public enum NewsMenuCommands implements Commands{
    // TODO: Implement commands.

    ;
    private final String pattern;

    NewsMenuCommands(String pattern) {
        this.pattern = pattern;
    }

    @Override
    // >>> getting pattern to match it with regex
    public String getPattern() {
        return pattern;
    }
}

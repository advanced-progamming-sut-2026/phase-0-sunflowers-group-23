package app.enums.commands;

public enum CollectionMenuCommands implements Commands{
    // TODO: Implement commands.

    ;
    private final String pattern;

    CollectionMenuCommands(String pattern) {
        this.pattern = pattern;
    }

    @Override
    // >>> getting pattern to match it with regex
    public String getPattern() {
        return pattern;
    }
}

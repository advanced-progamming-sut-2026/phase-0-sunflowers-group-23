package app.enums.commands;

public enum EnterMenuCommands implements Commands{
    // TODO: Implement commands.
    ;
    private final String pattern;

    EnterMenuCommands(String pattern) {
        this.pattern = pattern;
    }

    @Override
    // >>> getting pattern to match it with regex
    public String getPattern() {
        return pattern;
    }
}

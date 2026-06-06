package app.enums.commands;

public enum SignupMenuCommands implements Commands{
    // TODO: Implement commands.

    ;
    private final String pattern;

    SignupMenuCommands(String pattern) {
        this.pattern = pattern;
    }

    @Override
    // >>> getting pattern to match it with regex
    public String getPattern() {
        return pattern;
    }
}

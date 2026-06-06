package app.enums.commands;

public enum GlobalCommand implements Commands{
    // TODO: Implement commands.
    CHANGE_MENU("\\s*menu\\s+enter\\s+(?<name>.*?)\\s*"),
    ;
    private final String pattern;

    GlobalCommand(String pattern) {
        this.pattern = pattern;
    }

    @Override
    // >>> getting pattern to match it with regex
    public String getPattern() {
        return pattern;
    }

}
// >>> this enum is for commands that all menu's share

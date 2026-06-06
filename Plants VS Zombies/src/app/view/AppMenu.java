package app.view;

import java.util.Scanner;

public interface AppMenu {
    void checkCommand(Scanner scanner);

    // >>> Handling commands that all menu's have so
    //     we don't need to write then in each menu.

    default void handleChangeMenu(String input){}
    default void handleShowMenu(String input){}
    default void handleExitMenu(String input){}
}
// >>> This is an Interface that all menu's implement so they can have same type


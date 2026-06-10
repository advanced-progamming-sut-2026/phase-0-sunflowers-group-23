package app.controller;

// >>> An interface that all controllers implement for their common managements
public interface Controller {

    // >>> Handling commands that all menu's have so
    //     we don't need to write then in each menu.
    default void handleChangeMenu(String input){}
    default void handleShowMenu(String input){}
    default void handleExitMenu(String input){}
}

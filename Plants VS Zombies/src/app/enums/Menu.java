package app.enums;

import app.view.*;

import java.util.Scanner;

public enum Menu {
    SignupMenu(new SignupMenu()),
    MainMenu(new MainMenu()),
    GameMenu(new GameMenu()),
    EnterMenu(new EnterMenu()),
    SettingMenu(new SettingMenu()),
    ProfileMenu(new ProfileMenu()),
    NewsMenu(new NewsMenu()),
    TravelLogMenu(new TravelLogMenu())
    ;
    private final AppMenu menu;

    Menu(AppMenu menu) {
        this.menu = menu;
    }
    public void checkCommand(Scanner scanner){
        this.menu.checkCommand(scanner);
    }
}

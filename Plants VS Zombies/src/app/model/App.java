package app.model;

import app.enums.Menu;
import app.model.user.GameProgress;
import app.model.user.User;
import game.entity.plant.Plant;
import game.entity.zombie.Zombie;

import java.util.List;


public class App {
    private static Menu currentMenu;
    private static List<User> allUsers;
    private static List<Zombie> allZombies;
    private static List<Plant> allPlants;
    private static User currentUser;
    private static GameProgress currentProgress;

    public Plant getPlantByName(String plantName) {return null;}
    public Zombie getZombieByName(String zombieName) {return null;}
    public static User getCurrentUser() { return currentUser; }
    public static void setCurrentUser(User user) { currentUser = user; }
    public static GameProgress getCurrentProgress() { return currentProgress; }
    public static void setCurrentProgress(GameProgress progress) { currentProgress = progress; }
    public static void saveCurrentProgress(){};
    public static void loadUserProgress(String username){};
}

package app.model;

import app.enums.Menu;
import app.model.user.User;
import game.entity.plant.Plant;
import game.entity.zombie.Zombie;

import java.util.List;


public class App {
    private static Menu currentMenu;
    private static List<User> allUsers;
    private static List<Zombie> allZombies;
    private static List<Plant> allPlants;

    public Plant getPlantByName(String plantName) {return null;}
    public Zombie getZombieByName(String zombieName) {return null;}
}

package game.world;

import app.enums.GameState;
import game.entity.lawnmower.LawnMower;
import game.entity.sun.Sun;
import game.entity.wave.*;

import java.util.ArrayList;
import java.util.List;

// >>> Represents current game world state.
public class GameWorld
{
    // -> Properties
    private int sunAmount; // Current player sun amount
    private List<Sun> suns; // All active suns in game
    private GameState gameState;
    private List<LawnMower> lawnMowers;
    private ArrayList<Wave> waves;


    // -> Constructor

    public GameWorld()
    {
        this.suns = new ArrayList<>();
    }


    // -> Methods

    // Returns current sun amount.
    public int getSunAmount()
    {
        return sunAmount;
    }

    // Adds suns to player storage.
    public void addSunAmount(int amount)
    {
        // TODO: implement

        this.sunAmount += amount;
    }

    // Removes suns from player storage.
    public void removeSunAmount(int amount)
    {
        // TODO: implement

        this.sunAmount -= amount;
    }

    // Returns all active suns.
    public List<Sun> getSuns()
    {
        return suns;
    }

    // Adds new sun to game world.
    public void addSun(Sun sun)
    {
        // TODO: implement

        suns.add(sun);
    }

    // Removes sun from game world.
    public void removeSun(Sun sun)
    {
        // TODO: implement

        suns.remove(sun);
    }
}
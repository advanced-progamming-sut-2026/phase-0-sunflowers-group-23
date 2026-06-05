package game.world;

import game.entity.sun.Sun;

import java.util.ArrayList;
import java.util.List;

// >>> Represents entire runtime state of an active game.
public class GameWorld
{
    // -> Properties

    private long currentTick; // Current game time

    private int sunAmount; // Player available suns

    private List<Sun> suns; // All suns existing inside game world


    // -> Constructor

    public GameWorld()
    {
        this.suns = new ArrayList<>();
    }


    // -> Methods

    // Returns current tick.
    public long getCurrentTick()
    {
        // TODO: implement

        return 0;
    }

    // Updates current tick.
    public void setCurrentTick(long currentTick)
    {
        // TODO: implement
    }

    // Returns player sun amount.
    public int getSunAmount()
    {
        // TODO: implement

        return 0;
    }

    // Adds suns to player storage.
    public void addSunAmount(int amount)
    {
        // TODO: implement
    }

    // Removes suns from player storage.
    public void removeSunAmount(int amount)
    {
        // TODO: implement
    }

    // Returns all active suns.
    public List<Sun> getSuns()
    {
        // TODO: implement

        return null;
    }

    // Registers new sun.
    public void addSun(Sun sun)
    {
        // TODO: implement
    }

    // Removes existing sun.
    public void removeSun(Sun sun)
    {
        // TODO: implement
    }
}
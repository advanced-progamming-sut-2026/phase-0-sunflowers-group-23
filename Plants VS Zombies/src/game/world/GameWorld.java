package game.world;

import app.enums.GameState;
import game.entity.sun.Sun;
import game.world.playground.Grid;
import game.world.seasons.Season;

import java.util.List;

// >>> Represents current state of the game world.
public class GameWorld
{
    // -> Properties

    private Season currentSeason;
    private int sunAmount; // Player suns
    private List<Sun> suns; // Existing suns
    private Grid grid; // Current game grid
    private WorldRule worldRule; // Active world rules
    private GameState gameState;


    // -> Methods

    // Returns current sun amount.
    public int getSunAmount()
    {
        // TODO: implement
        return 0;
    }

    // Adds suns.
    public void addSunAmount(int amount)
    {
        // TODO: implement
    }

    // Removes suns.
    public void removeSunAmount(int amount)
    {
        // TODO: implement
    }

    // Returns all suns.
    public List<Sun> getSuns()
    {
        // TODO: implement
        return null;
    }

    // Adds a sun.
    public void addSun(Sun sun)
    {
        // TODO: implement
    }

    // Removes a sun.
    public void removeSun(Sun sun)
    {
        // TODO: implement
    }

    // Returns game grid.
    public Grid getGrid()
    {
        // TODO: implement
        return null;
    }

    // Returns active world rule.
    public WorldRule getWorldRule()
    {
        // TODO: implement
        return null;
    }

    public GameState getGameState()
    {
        return gameState;
    }

    public void setGameState(GameState gameState)
    {
        this.gameState = gameState;
    }
}
package game.engine;

import game.engine.time.GameClock;
import game.engine.time.TickProcessor;
import game.world.GameWorld;

// >>> Coordinates all time-based game simulations.
public class GameSimulationEngine
{
    // -> Properties

    private GameWorld gameWorld; // Current game world

    private GameClock gameClock; // Current game clock

    private TickProcessor tickProcessor; // Tick execution manager


    // -> Methods

    // Advances game time.
    public void advanceTime(long ticks)
    {
        // TODO: implement
    }

    // Returns current game world.
    public GameWorld getGameWorld()
    {
        // TODO: implement

        return gameWorld;
    }

    // Returns current game clock.
    public GameClock getGameClock()
    {
        // TODO: implement

        return gameClock;
    }
}
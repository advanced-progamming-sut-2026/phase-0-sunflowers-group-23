package game.service.sun;

import game.engine.time.GameClock;
import game.world.GameWorld;

// >>> Decides when a new sky sun should appear.
public class SunDropScheduler
{
    // -> Properties
    private GameWorld gameWorld; // Current game world
    private long lastSpawnTick; // Last spawn time
    private GameClock gameClock;

    // -> Methods
    // Checks spawn condition.
    public boolean shouldSpawnSun()
    {
        // TODO: implement

        return false;
    }

    // Calculates next spawn interval.
    public long calculateSpawnInterval()
    {
        // TODO: implement

        return 0;
    }

    // Registers successful spawn.
    public void registerSpawn()
    {
        // TODO: implement
    }

    // Returns last spawn tick.
    public long getLastSpawnTick()
    {
        // TODO: implement

        return 0;
    }
}
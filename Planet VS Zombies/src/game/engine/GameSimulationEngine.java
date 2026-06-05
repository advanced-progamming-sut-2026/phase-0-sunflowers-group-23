package game.engine;

import game.engine.time.GameClock;
import game.engine.time.TickProcessor;
import game.world.GameSession;

// >>> Coordinates game simulation flow.
public class GameSimulationEngine
{
    // -> Properties
    private GameSession gameSession; // Active game session
    private GameClock gameClock; // Current game clock
    private TickProcessor tickProcessor; // Tick executor

    // -> Methods
    // Advances simulation by given ticks.
    public void advanceTime(long ticks)
    {
        // TODO: Implement method.
    }

    // Returns active game session.
    public GameSession getGameSession()
    {
        // TODO: Implement method.
        return null;
    }

    // Returns game clock.
    public GameClock getGameClock()
    {
        // TODO: Implement method.
        return null;
    }
}
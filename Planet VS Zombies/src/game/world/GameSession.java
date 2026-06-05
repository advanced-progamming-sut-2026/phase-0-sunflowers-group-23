package game.world;

import game.engine.time.GameClock;

// >>> Represents current state of an active game.
public class GameSession
{
    // -> Properties
    private GameClock gameClock; // Current game clock

    private Board board; // Active game board

    private Wave currentWave; // Current wave

    private SunStorage sunStorage; // Player sun storage

    private PlantFoodStorage plantFoodStorage; // Plant food storage

    // -> Methods
    // Returns current game clock.
    public GameClock getGameClock()
    {
        // TODO: Implement method.
        return null;
    }

    // Returns current board.
    public Board getBoard()
    {
        // TODO: Implement method.
        return null;
    }

    // Returns current wave.
    public Wave getCurrentWave()
    {
        // TODO: Implement method.
        return null;
    }

    // Returns sun storage.
    public SunStorage getSunStorage()
    {
        // TODO: Implement method.
        return null;
    }

    // Returns plant food storage.
    public PlantFoodStorage getPlantFoodStorage()
    {
        // TODO: Implement method.
        return null;
    }
}
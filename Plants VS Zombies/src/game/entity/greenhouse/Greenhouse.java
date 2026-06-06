package game.entity.greenhouse;

import java.util.List;

// >>> Represents player's greenhouse.
public class Greenhouse
{
    // -> Properties
    private List<GreenhousePot> pots;

    // -> Methods

    // Returns all greenhouse pots.
    public List<GreenhousePot> getPots()
    {
        // TODO: implement
        return pots;
    }

    // Finds pot by coordinates.
    public GreenhousePot getPot(
            int x,
            int y
    )
    {
        // TODO: implement
        return null;
    }

    // Returns total pot count.
    public int getPotCount()
    {
        // TODO: implement
        return 0;
    }
}
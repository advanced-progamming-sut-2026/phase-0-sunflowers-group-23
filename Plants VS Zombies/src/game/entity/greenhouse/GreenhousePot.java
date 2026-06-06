package game.entity.greenhouse;

import common.model.Position;

// >>> Represents a single greenhouse pot.
public class GreenhousePot
{
    // -> Properties
    private Position position;

    private boolean unlocked;

    private GreenhousePlant plant;

    // -> Methods

    // Returns x & y coordinate.
    public Position getPosition()
    {
        // TODO: implement
        return position;
    }

    // Returns whether pot is unlocked.
    public boolean isUnlocked()
    {
        // TODO: implement
        return unlocked;
    }

    // Unlocks pot permanently.
    public void unlock()
    {
        // TODO: implement
    }

    // Returns planted crop.
    public GreenhousePlant getPlant()
    {
        // TODO: implement
        return plant;
    }

    // Plants crop in pot.
    public void setPlant(
            GreenhousePlant plant
    )
    {
        // TODO: implement
        this.plant = plant;
    }

    // Returns whether pot is empty.
    public boolean isEmpty()
    {
        // TODO: implement
        return false;
    }
}
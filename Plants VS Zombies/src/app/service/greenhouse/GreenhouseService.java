package app.service.greenhouse;

import game.entity.greenhouse.*;

// >>> Handles greenhouse operations.
public class GreenhouseService
{
    // -> Properties
    private Greenhouse greenhouse;
    private PlantBoostInventory boostInventory;

    // -> Methods

    // Shows greenhouse state.
    public void showGreenhouse()
    {
        // TODO: implement
    }

    // Unlocks selected pot.
    public boolean unlockPot(
            int x,
            int y
    )
    {
        // TODO: implement
        return false;
    }

    // Plants random crop.
    public boolean plant(
            int x,
            int y
    )
    {
        // TODO: implement
        return false;
    }

    // Collects completed crop.
    public boolean collect(
            int x,
            int y
    )
    {
        // TODO: implement
        return false;
    }

    // Accelerates crop growth.
    public boolean grow(
            int x,
            int y
    )
    {
        // TODO: implement
        return false;
    }

    // Calculates required gems.
    public int calculateGrowCost(
            GreenhousePlant plant
    )
    {
        // TODO: implement
        return 0;
    }

    // Returns whether planting is possible.
    public boolean canPlant(
            int x,
            int y
    )
    {
        // TODO: implement
        return false;
    }

    // Returns whether collection is possible.
    public boolean canCollect(
            int x,
            int y
    )
    {
        // TODO: implement
        return false;
    }
}
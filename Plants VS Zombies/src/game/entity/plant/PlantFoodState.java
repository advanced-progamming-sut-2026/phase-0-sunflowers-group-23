package game.entity.plant;

// >>> Stores temporary plant food state.
public class PlantFoodState
{
    // -> Properties
    private boolean active; // Is plant food active
    private long startTick; // Activation tick
    private long durationTicks; // Effect duration

    // -> Methods
    // Returns activation state.
    public boolean isActive()
    {
        // TODO: implement
        return false;
    }

    // Activates plant food.
    public void activate(long tick)
    {
        // TODO: implement
    }

    // Deactivates plant food.
    public void deactivate()
    {
        // TODO: implement
    }

    // Returns activation tick.
    public long getStartTick()
    {
        // TODO: implement
        return 0;
    }

    // Returns duration.
    public long getDurationTicks()
    {
        // TODO: implement
        return 0;
    }
}
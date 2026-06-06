package game.entity.plant;

// >>> Represents plant cooldown state.
public class PlantCooldown
{
    // -> Properties
    private long cooldownTicks; // Cooldown duration
    private long lastPlantTick; // Last planting tick


    // -> Methods
    // Returns whether plant can be planted.
    public boolean isAvailable(long currentTick)
    {
        // TODO: implement
        return false;
    }

    // Starts cooldown.
    public void startCooldown(long currentTick)
    {
        // TODO: implement
    }

    // Removes cooldown immediately.
    public void clearCooldown()
    {
        // TODO: implement
    }
}

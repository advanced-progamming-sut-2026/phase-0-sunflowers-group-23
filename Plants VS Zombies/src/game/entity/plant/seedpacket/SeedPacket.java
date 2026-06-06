package game.entity.plant.seedpacket;

import app.enums.plant.PlantType;
import game.entity.plant.PlantCooldown;

// >>> Represents one seed packet in seed bank.
public class SeedPacket
{
    // -> Properties
    private PlantType plantType;
    private PlantCooldown cooldown;


    // -> Methods

    // Returns plant type.
    public PlantType getPlantType()
    {
        // TODO: implement
        return plantType;
    }

    // Changes plant type.
    public void setPlantType(PlantType plantType)
    {
        // TODO: implement
        this.plantType = plantType;
    }

    // Returns cooldown object.
    public PlantCooldown getCooldown()
    {
        // TODO: implement
        return cooldown;
    }

    // Changes cooldown.
    public void setCooldown(PlantCooldown cooldown)
    {
        // TODO: implement
        this.cooldown = cooldown;
    }

    // Checks whether packet can be used.
    public boolean isAvailable(long currentTick)
    {
        // TODO: implement
        return false;
    }

    // Starts cooldown after planting.
    public void startCooldown(long currentTick)
    {
        // TODO: implement
    }
}
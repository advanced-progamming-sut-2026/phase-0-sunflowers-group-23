package game.service.plant;

import app.enums.plant.PlantType;
import game.entity.plant.seedpacket.SeedBank;
import game.entity.plant.seedpacket.SeedPacket;

// >>> Handles seed packet operations.
public class SeedPacketService
{
    // -> Properties
    private SeedBank seedBank;


    // -> Methods

    // Returns seed bank.
    public SeedBank getSeedBank()
    {
        // TODO: implement
        return seedBank;
    }

    // Finds packet for specific plant.
    public SeedPacket findPacket(PlantType plantType)
    {
        // TODO: implement
        return null;
    }

    // Checks whether plant can be planted.
    public boolean canPlant(
            PlantType plantType,
            long currentTick)
    {
        // TODO: implement
        return false;
    }

    // Starts packet cooldown.
    public void registerPlanting(
            PlantType plantType,
            long currentTick)
    {
        // TODO: implement
    }
}
package game.entity.greenhouse;

import app.enums.greenhouse.GreenhousePlantType;
import app.enums.plant.PlantType;

import java.time.LocalDateTime;

// >>> Represents planted crop inside greenhouse.
public class GreenhousePlant
{
    // -> Properties
    private GreenhousePlantType greenhouseType;
    private PlantType plantType;
    private LocalDateTime plantedAt;
    private LocalDateTime readyAt;
    private LocalDateTime lastHarvestTime;
    private int productionValue;

    // -> Methods

    // Returns greenhouse crop type.
    public GreenhousePlantType getGreenhouseType()
    {
        // TODO: implement
        return greenhouseType;
    }

    // Returns plant type.
    public PlantType getPlantType()
    {
        // TODO: implement
        return plantType;
    }

    // Returns planting time.
    public LocalDateTime getPlantedAt()
    {
        // TODO: implement
        return plantedAt;
    }

    // Returns completion time.
    public LocalDateTime getReadyAt()
    {
        // TODO: implement
        return readyAt;
    }

    // Returns whether crop is fully grown.
    public boolean isReady()
    {
        // TODO: implement
        return false;
    }

    // Returns remaining hours.
    public long getRemainingHours()
    {
        // TODO: implement
        return 0;
    }

    // Instantly completes growth.
    public void completeGrowth()
    {
        // TODO: implement
    }

    public LocalDateTime getLastHarvestTime() {
        return lastHarvestTime;
    }

    public void setLastHarvestTime(LocalDateTime lastHarvestTime) {
        this.lastHarvestTime = lastHarvestTime;
    }

    public int getProductionValue() {
        return productionValue;
    }

    public void setProductionValue(int productionValue) {
        this.productionValue = productionValue;
    }
}
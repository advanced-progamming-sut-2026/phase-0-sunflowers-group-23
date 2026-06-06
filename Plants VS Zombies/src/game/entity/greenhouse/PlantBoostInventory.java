package game.entity.greenhouse;

import app.enums.plant.PlantType;

import java.util.Set;

// >>> Stores available plant boosts.
public class PlantBoostInventory
{
    // -> Properties
    private Set<PlantType> boostedPlants;

    // -> Methods

    // Returns whether boost exists.
    public boolean hasBoost(
            PlantType plantType
    )
    {
        // TODO: implement
        return false;
    }

    // Stores boost.
    public void addBoost(
            PlantType plantType
    )
    {
        // TODO: implement
    }

    // Consumes boost.
    public boolean consumeBoost(
            PlantType plantType
    )
    {
        // TODO: implement
        return false;
    }
}
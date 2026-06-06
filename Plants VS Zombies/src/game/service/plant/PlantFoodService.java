package game.service.plant;

import game.entity.plant.Plant;
import game.entity.plant.PlantFoodInventory;
import game.world.GameWorld;

// >>> Handles plant food usage and management.
public class PlantFoodService
{
    // -> Properties
    private GameWorld gameWorld;
    private PlantFoodInventory inventory;


    // -> Methods

    // Returns plant food inventory.
    public PlantFoodInventory getInventory()
    {
        // TODO: implement
        return inventory;
    }

    // Gives one plant food to player.
    public void collectPlantFood()
    {
        // TODO: implement
    }

    // Uses plant food on target plant.
    public boolean activatePlantFood(Plant plant)
    {
        // TODO: implement
        return false;
    }

    // Checks whether plant food can be used.
    public boolean canUsePlantFood(Plant plant)
    {
        // TODO: implement
        return false;
    }

    // Removes one plant food from inventory.
    public void consumePlantFood()
    {
        // TODO: implement
    }
}
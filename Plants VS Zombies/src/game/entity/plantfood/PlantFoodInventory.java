package game.entity.plant;

// >>> Stores available plant foods for player.
public class PlantFoodInventory
{
    // -> Constants
    private static final int MAX_AMOUNT = 3;

    // -> Properties
    private int amount;


    // -> Methods
    // Returns current plant food amount.
    public int getAmount()
    {
        // TODO: implement
        return amount;
    }

    // Changes current amount.
    public void setAmount(int amount)
    {
        // TODO: implement
        this.amount = amount;
    }

    // Returns maximum capacity.
    public int getMaxAmount()
    {
        // TODO: implement
        return MAX_AMOUNT;
    }

    // Checks whether inventory is full.
    public boolean isFull()
    {
        // TODO: implement
        return false;
    }

    // Checks whether at least one plant food exists.
    public boolean hasPlantFood()
    {
        // TODO: implement
        return false;
    }

    // Adds plant food.
    public void addPlantFood()
    {
        // TODO: implement
    }

    // Consumes one plant food.
    public boolean consumePlantFood()
    {
        // TODO: implement
        return false;
    }

    // Clears inventory.
    public void clear()
    {
        // TODO: implement
    }
}
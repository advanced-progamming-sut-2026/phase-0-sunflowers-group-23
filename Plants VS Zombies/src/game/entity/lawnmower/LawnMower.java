package game.entity.lawnmower;

// >>> Represents a single lawn mower in a lane.
public class LawnMower
{
    // -> Properties
    private int row; // Lane number
    private boolean used; // Has already been triggered

    // -> Methods
    // Returns mower row.
    public int getRow()
    {
        // TODO
        return row;
    }

    // Changes mower row.
    public void setRow(int row)
    {
        // TODO
        this.row = row;
    }

    // Returns usage state.
    public boolean isUsed()
    {
        // TODO
        return used;
    }

    // Activates mower.
    public void trigger()
    {
        // TODO
        used = true;
    }

    public void destroyZombiesInRow()
    {
        // TODO
    }
}
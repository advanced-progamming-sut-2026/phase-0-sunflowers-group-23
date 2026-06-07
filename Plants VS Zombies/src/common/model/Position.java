package common.model;

// >>> Represents a coordinate inside game world.
public class Position
{
    // -> Properties
    private float x; // Column
    private float y; // Row

    public Position(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // -> Methods

    // Returns x coordinate.
    public float getX()
    {
        // TODO: implement
        return x;
    }

    // Returns y coordinate.
    public float getY()
    {
        // TODO: implement
        return y;
    }

    // Changes x coordinate.
    public void setX(float x)
    {
        // TODO: implement
        this.x = x;
    }

    // Changes y coordinate.
    public void setY(float y)
    {
        // TODO: implement
        this.y = y;
    }
}
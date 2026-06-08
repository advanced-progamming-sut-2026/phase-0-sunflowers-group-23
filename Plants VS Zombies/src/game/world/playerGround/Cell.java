package game.world.playerGround;

import common.model.Position;

// >>> Represents a single tile inside the game map.
public class Cell
{
    // -> Properties

    private Position position; // Cell position

    private CellType type; // Cell type


    // -> Methods

    // Returns position.
    public Position getPosition()
    {
        // TODO: implement
        return null;
    }

    // Returns cell type.
    public CellType getType()
    {
        // TODO: implement
        return null;
    }

    // Changes cell type.
    public void setType(CellType type)
    {
        // TODO: implement
    }

    // Determines whether planting is allowed.
    public boolean isPlantable()
    {
        // TODO: implement
        return false;
    }
}

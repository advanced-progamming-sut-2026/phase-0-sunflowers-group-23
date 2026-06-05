package game.entity.sun;

import app.enums.sun.*;
import common.model.Position;

// >>> Base class for all suns existing in game world.
public abstract class Sun
{
    // -> Properties

    protected SunType type; // Sun type
    protected SunState state; // Current state
    protected SunSourceType sourceType;
    protected Position position; // Current position
    protected int value; // Collected sun amount


    // -> Methods
    // Returns sun type.
    public SunType getType()
    {
        // TODO: implement
        return type;
    }

    // Returns current state.
    public SunState getState()
    {
        // TODO: implement
        return state;
    }

    // Changes current state.
    public void setState(SunState state)
    {
        // TODO: implement
        this.state = state;
    }

    // Returns current position.
    public Position getPosition()
    {
        // TODO: implement
        return position;
    }

    // Changes position.
    public void setPosition(Position position)
    {
        // TODO: implement
        this.position = position;
    }

    // Returns sun value.
    public int getValue()
    {
        // TODO: implement
        return value;
    }

    public SunSourceType getSourceType()
    {
        return sourceType;
    }

    // Determines whether sun can be collected.
    public abstract boolean isCollectable();
}
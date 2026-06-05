package game.entity.sun;

import app.enums.sun.*;
import common.model.Position;

// >>> Sun produced by a plant.
public class PlantSun extends Sun
{
    // -> Constructor

    public PlantSun(SunType type,
                    Position position,
                    int value)
    {
        this.type = type;
        this.position = position;
        this.value = value;

        this.state = SunState.ON_PLANT;
        this.sourceType = SunSourceType.PLANT;
    }


    // -> Methods

    // Determines whether plant sun can be collected.
    @Override
    public boolean isCollectable()
    {
        // TODO: implement
        return true;
    }
}
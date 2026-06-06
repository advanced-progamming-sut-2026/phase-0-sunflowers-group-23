package game.entity.plant.ability;

import game.entity.plant.Plant;
import game.world.GameWorld;

// >>> Base implementation for plant abilities.
public abstract class AbstractPlantAbility
        implements PlantAbility
{
    // Updates ability state.
    @Override
    public void update(
            Plant plant,
            GameWorld world,
            long currentTick
    )
    {
        // TODO: implement
    }
}
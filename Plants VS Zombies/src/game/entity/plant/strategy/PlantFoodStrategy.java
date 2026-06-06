package game.entity.plant.strategy;

import game.entity.plant.Plant;
import game.world.GameWorld;

// >>> Defines plant food effect behavior.
public interface PlantFoodStrategy
{
    void activate(
            Plant plant,
            GameWorld world,
            long currentTick
    );
}

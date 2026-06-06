package game.entity.plant.strategy;

import game.entity.plant.Plant;
import game.world.GameWorld;

// >>> Defines sun generation behavior.
public interface SunProductionStrategy
{
    // Produces sun.
    void produceSun(
            Plant plant,
            GameWorld world
    );
}
package game.entity.plant.strategy;

import game.entity.plant.Plant;
import game.world.GameWorld;

// >>> Defines explosion behavior of a plant.
public interface ExplosionStrategy
{
    // Executes explosion.
    void explode(
            Plant plant,
            GameWorld world
    );
}
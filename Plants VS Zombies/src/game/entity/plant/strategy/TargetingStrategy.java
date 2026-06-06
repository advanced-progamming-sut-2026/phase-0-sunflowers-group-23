package game.entity.plant.strategy;
import game.entity.plant.Plant;
import game.entity.zombie.Zombie;
import game.world.GameWorld;

import java.util.List;

// >>> Defines target selection behavior.
public interface TargetingStrategy
{
    // Selects attack targets.
    List<Zombie> selectTargets(
            Plant plant,
            GameWorld world
    );
}

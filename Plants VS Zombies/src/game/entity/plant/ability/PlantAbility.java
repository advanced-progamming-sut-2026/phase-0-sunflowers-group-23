package game.entity.plant.ability;
import game.entity.plant.Plant;
import game.world.GameWorld;


// >>> Represents a reusable plant ability.
public interface PlantAbility
{
    // Executes ability logic.
    void update(
            Plant plant,
            GameWorld gameWorld,
            long currentTick);
}

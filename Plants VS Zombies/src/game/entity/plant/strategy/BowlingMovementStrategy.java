package game.entity.plant.strategy;

import game.entity.plant.Plant;
import game.world.GameWorld;

public interface BowlingMovementStrategy {

    void doBowlingMovement(
            Plant plant,
            GameWorld world
    );
}
// >>> This is for one of the minigames
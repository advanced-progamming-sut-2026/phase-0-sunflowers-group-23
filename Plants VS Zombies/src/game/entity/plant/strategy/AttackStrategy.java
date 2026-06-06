package game.entity.plant.strategy;

import game.entity.plant.Plant;
import game.entity.zombie.Zombie;
import game.world.GameWorld;

import java.util.List;

public interface AttackStrategy
{
    void attack(
            Plant plant,
            List<Zombie> targets,
            GameWorld world,
            long currentTick
    );
}
package game.entity.zombie.ability;

import game.entity.zombie.Zombie;
import game.world.GameWorld;

public interface ZombieAbility {

    void update(
            Zombie zombie,
            GameWorld gameWorld,
            long currentTick);

    void applyAbility(GameWorld world);
}

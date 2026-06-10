package game.entity.zombie.strategy.takedamage;

import game.world.GameWorld;

public interface TakingDamageStrategy {

    void takeDamage(GameWorld world, double amount);
}

package game.entity.zombie.strategy.takedamage;

import game.world.GameWorld;

public class InvulnerableTakingDamage implements TakingDamageStrategy{
    @Override
    public void takeDamage(GameWorld world, double amount) {

    }
    // >>> taking damage for imp dragon gets handled here (it ignores fire shots)
}

package game.entity.zombie.strategy.takedamage;

import game.world.GameWorld;

public class ElementalTakingDamage implements TakingDamageStrategy{

    @Override
    public void takeDamage(GameWorld world, double amount) {

    }

    /*
        TODO : If projectile's type is Ice remove dynamite ability from explorer.
               taking damage for imp dragon gets handled here (it ignores fire shots).
               taking damage for explorer gets handled here
               (ice -> removes its torch) (fire -> lightens up its torch).

     */
}

package game.entity.effect;

import game.entity.plant.Plant;

public class BurnEffect
        extends TimedEffect
{
    private int damagePerTick;

    public int getDamagePerTick()
    {
        return damagePerTick;
    }

    @Override
    public void apply(Plant plant) {

    }
}
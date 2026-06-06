package game.entity.effect;

import app.enums.effect.EffectType;
import game.entity.plant.Plant;

public abstract class Effect
{
    public EffectType type;
    public abstract void apply(Plant plant);
}

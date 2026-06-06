package game.entity.plant.ability;

import game.entity.plant.Plant;
import game.entity.plant.strategy.AttackStrategy;
import game.entity.plant.strategy.TargetingStrategy;
import game.entity.zombie.Zombie;
import game.world.GameWorld;

import java.util.List;

public class AttackAbility
        extends AbstractPlantAbility
{
    private TargetingStrategy targetingStrategy;
    private AttackStrategy attackStrategy;

    @Override
    public void update(
            Plant plant,
            GameWorld world,
            long currentTick
    )
    {
        List<Zombie> targets =
                targetingStrategy.selectTargets(
                        plant,
                        world
                );

        if (targets.isEmpty())
        {
            return;
        }

        attackStrategy.attack(
                plant,
                targets,
                world,
                currentTick
        );
    }

    public AttackStrategy getAttackStrategy()
    {
        return attackStrategy;
    }

    public void setAttackStrategy(
            AttackStrategy attackStrategy
    )
    {
        this.attackStrategy = attackStrategy;
    }

    public TargetingStrategy getTargetingStrategy()
    {
        return targetingStrategy;
    }

    public void setTargetingStrategy(
            TargetingStrategy targetingStrategy
    )
    {
        this.targetingStrategy = targetingStrategy;
    }
}
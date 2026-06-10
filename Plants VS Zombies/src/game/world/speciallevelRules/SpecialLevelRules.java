package game.world.speciallevelRules;

import game.world.GameWorld;
import game.world.WorldRule;

public abstract class SpecialLevelRules {
    protected WorldRule worldRule;

    abstract void manageApplyingRule(GameWorld world);
}

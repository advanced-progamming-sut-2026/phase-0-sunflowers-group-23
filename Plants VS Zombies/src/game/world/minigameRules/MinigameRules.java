package game.world.minigameRules;

import game.world.GameWorld;
import game.world.WorldRule;

public abstract class MinigameRules {
    protected WorldRule worldRule;

    abstract void manageApplyingRule(GameWorld world);
}

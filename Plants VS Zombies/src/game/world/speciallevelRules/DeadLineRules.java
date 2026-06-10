package game.world.speciallevelRules;

import common.model.Position;
import game.entity.zombie.Zombie;
import game.world.GameWorld;

public class DeadLineRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void drawDeadLine(){}
    public Position getDeadLinePosition(){}
    public void checkZombieCrossingDeadLine(Zombie zombie){};
    public void showDeadLineWarning(){};
    public boolean hasZombieCrossedDeadLine(Zombie zombie){};
    public void applyDeadLineEffect(){};
}

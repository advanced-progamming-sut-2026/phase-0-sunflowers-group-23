package game.world.speciallevelRules;

import game.entity.plant.Plant;
import game.world.GameWorld;

public class LovePlantsRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void setPlantLossLimit(){};
    public void trackPlantLosses(){};
    public void checkPlantLossCount(){};
    public int getRemainingAllowedLosses(){};
    public void showPlantLossWarning(){};
    public void registerPlantDeath(Plant plant){};
    public boolean isGameOverFromPlantLoss(){};
}

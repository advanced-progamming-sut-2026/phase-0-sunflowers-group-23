package game.world.speciallevelRules;

import game.world.GameWorld;

public class NightOpsRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void disableSkySun(){};
    public void enablePlantSunOnly(){};
    public boolean isSkySunDisabled(){};
    public void adjustInitialSun(){};
    public void restrictSunflowerPlants(){};
    public void setupNightEnvironment(){};
}

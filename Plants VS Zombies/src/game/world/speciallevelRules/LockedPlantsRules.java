package game.world.speciallevelRules;

import app.enums.plant.PlantType;
import game.world.GameWorld;

import java.util.List;

public class LockedPlantsRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void lockPlantFamilies(){};
    public void lockSpecificPlants(){};
    public boolean isPlantLocked(PlantType plantType){};
    public List<PlantType> getAvailablePlants(){};
    public void unlockPlant(PlantType plantType){};
    public void applyFamilyLockRule(){};
}

package game.world.speciallevelRules;

import app.enums.plant.PlantType;
import game.world.GameWorld;

public class ConveyorBeltRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void initializeConveyorBelt(){};
    public PlantType getRandomPlantFromConveyor(){}
    public void spawnPlantFromConveyor(){}
    public void updateConveyorTimer(){}
    public boolean isConveyorPlantAvailable(PlantType plantType){}
    public void removePlantSelectionMenu(){}
}

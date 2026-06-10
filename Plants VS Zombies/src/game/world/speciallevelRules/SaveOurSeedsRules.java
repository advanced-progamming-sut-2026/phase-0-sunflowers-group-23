package game.world.speciallevelRules;

import common.model.Position;
import game.entity.plant.Plant;
import game.world.GameWorld;

import java.util.List;

public class SaveOurSeedsRules extends SpecialLevelRules{

    @Override
    void manageApplyingRule(GameWorld world) {}
    public void placeProtectedPlants(){};
    public void markProtectedRows(){};
    public boolean isPlantProtected(Position position){};
    public void checkProtectedPlantEaten(Plant plant){};
    public void showWarningIndicators(){};
    public List<Position> getProtectedPlantPositions(){};
}

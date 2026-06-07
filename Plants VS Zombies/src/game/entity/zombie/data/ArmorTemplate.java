package game.entity.zombie.data;

import app.enums.zombie.ArmorFlag;
import app.enums.zombie.ArmorType;

import java.util.ArrayList;

public class ArmorTemplate {
    private ArmorType armorType;
    private int baseHealth;
    private ArrayList<ArmorFlag> armorFlags;
    private ArrayList<Float> armorLayerHealth;


}

// armorFlags -> each armor has some flags
// armorLayerHealth -> It dictates when to change the visual sprite of the armor to make it look damaged.

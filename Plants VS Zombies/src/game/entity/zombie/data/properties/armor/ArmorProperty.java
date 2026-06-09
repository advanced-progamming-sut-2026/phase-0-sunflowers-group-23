package game.entity.zombie.data.properties.armor;

import app.enums.zombie.Armor.ArmorFlag;
import app.enums.zombie.Armor.ArmorLayers;
import app.enums.zombie.Armor.ArmorType;

import java.util.ArrayList;

public class ArmorProperty {
    private String alias;
    private ArmorType armorType;
    private int baseHealth;
    private ArrayList<ArmorFlag> armorFlags;
    private ArrayList<ArmorLayers> armorLayers;
    private ArrayList<Double> armorLevelHealth;
    private String impactSoundEvent;
    private String dropSoundEvent;
    private ArrayList<String> particleLayerOverride;

}

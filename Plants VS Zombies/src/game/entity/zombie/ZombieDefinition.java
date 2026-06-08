package game.entity.zombie;

import app.enums.plant.PlantType;
import app.enums.zombie.ZombieSize;
import common.model.*;
import game.entity.zombie.properties.*;

import java.util.List;
import java.util.Map;

public class ZombieDefinition {
    private String alias;                       // first element of alias array in JSON

    // Basic stats :

    private Double hitPoints;
    private Double speed;
    private Double eatDPS;
    private Integer cost;
    private Integer wavePointCost;
    private Integer weight;

    // positioning :

    private ArtCenter artCenter;
    private ShadowOffset shadowOffset;
    private String groundTrackName;
    private ZombieSize size;

    // combat fields :

    private AttackRect attackRect;
    private HitRect hitRect;
    private Boolean canSpawnPlantFood;

    // Scaling coefficients :

    private List<ScaledProp> scaledProps;

    // Stats display :

    private List<ZombieStat> zombieStats;

    // Armor :

    private List<String> zombieArmorProps;      // RTID armor references
    private ArmorPropertySheet armor;           // Parsed armor data

    // Specialized property groups from properties package :

    private GargantuarProperties gargantuarProps;
    private RaProperties raProps;
    private ExplorerProperties explorerProps;
    private TombRaiserProperties tombRaiserProps;
    private IceAgeProperties iceAgeProps;
    private BeachProperties beachProps;
    private DarkAgesProperties darkAgesProps;
    private ProjectileProperties projectileProps;
    private SpecialMovementProperties movementProps;




    public static class ScaledProp {
        private String formula;    // for example "standard", "constant"
        private String key;        // for example "HitPoints", "EatDPS"
        private Double arg1, arg2;
    }

    public static class ZombieStat {
        private String type;   // for example "toughness", "speed"
        private String value;  // for example "toughness1", "speed2"
    }

}



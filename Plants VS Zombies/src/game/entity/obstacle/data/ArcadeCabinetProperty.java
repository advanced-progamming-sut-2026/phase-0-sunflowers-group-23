package game.entity.obstacle.data;

import common.model.MaxMin;
import common.model.Offset;
import game.entity.zombie.data.FilterList;
import game.entity.zombie.data.properties.ScalingProperty;

import java.util.List;

public class ArcadeCabinetProperty {
    private String objClassName;
    private String breakEffect;
    private boolean canBeMowed;
    private DamagePhases damagePhases;
    private int hitPoints;
    private String height;
    private MaxMin initialPhase;
    private String jamStyle;
    private FilterList plantingRestrictions;
    private String popAnim;
    private String popAnimDeathAnim;
    private Offset popAnimRenderOffset;
    private String popAnimRigClass;
    private ScalingProperty scalingProperty;
    private int timeAfterZombieCreationWhereCabinetDoesNotMove;
    private MaxMin timeBetweenSpawns;
    private int zombieSpawnOffset;
    private List<spawnableZombies> zombieTypesToSpawn;





    // >>> helper inner classes :

    public static class DamagePhases {
        public List<Phase> phases;
    }

    public static class Phase {
        public List<String> layers;
        public double startAtHealthPercent;
    }
    public static class spawnableZombies {
        public int weight;
        public String zombieTypeName;
    }
}

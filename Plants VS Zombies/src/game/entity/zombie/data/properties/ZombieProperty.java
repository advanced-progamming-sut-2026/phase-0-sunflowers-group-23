package game.entity.zombie.data.properties;

import app.enums.zombie.ZombieSize;
import common.model.Vector;
import common.model.Rect;
import common.model.ShadowOffset;
import game.entity.zombie.data.StatsData;

import java.util.List;

public abstract class ZombieProperty implements Property{
    private String primaryName;
    private List<String> aliases;
    private int eatDps;
    private int cost;
    private Vector artCenter;
    private Rect attackRect;
    private String groundTrackName;
    private boolean canSpawnPlantFood;
    private Rect hitRect;
    private int hitPoints;
    private ScalingProperty scalingProps;
    private ShadowOffset shadowOffset;
    private ZombieSize zombieSize;
    private int speed;
    private int wavePointCost;
    private int weight;
    private StatsData zombieStats;

}

package game.entity.zombie.data.properties;

import app.enums.zombie.ZombieSize;
import common.model.ArtCenter;
import common.model.AttackRect;
import common.model.HitRect;
import common.model.offset.ShadowOffset;
import game.entity.zombie.data.StatsData;

import java.util.List;

public class ZombieProperty {
    private String primaryName;
    private List<String> aliases;
    private int eatDps;
    private int cost;
    private ArtCenter artCenter;
    private AttackRect attackRect;
    private String groundTrackName;
    private boolean canSpawnPlantFood;
    private HitRect hitRect;
    private int hitPoints;
    private ScalingProperty scalingProps;
    private ShadowOffset shadowOffset;
    private ZombieSize zombieSize;
    private int speed;
    private int wavePointCost;
    private int weight;
    private StatsData zombieStats;

}

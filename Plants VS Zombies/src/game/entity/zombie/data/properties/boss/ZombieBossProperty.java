package game.entity.zombie.data.properties.boss;

import common.model.MaxMin;
import common.model.Rect;
import common.model.Vector;
import common.model.ShadowOffset;
import game.entity.zombie.data.properties.Property;

public abstract class ZombieBossProperty implements Property {
    private boolean canBeFlicked;
    private boolean canBePlantTossedStrong;
    private boolean canBePlantTossedWeak;
    private boolean canSpawnPlantFood;
    private boolean canTriggerZombieWin;
    private String crosshairAnimation;
    private String crosshairPopAnim;
    private double foeEatDamageReflectPct;
    private Vector gridExtents;
    private String groundTrackName;
    private boolean hideDuringIntro;
    private Rect hitRect;
    private boolean isValidPinchTarget;
    private MaxMin column;
    private double powerUpDamageModifier;
    private String rocketAnimation;
    private String rocketExplosionAnimation;
    private int scoreOverride;
    private ShadowOffset shadowOffset;
    private Vector shadowScaling;

}

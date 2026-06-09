package game.entity.zombie.data.properties;

import app.enums.zombie.ImpType;
import common.model.offset.AlmanacOffset;
import common.model.offset.HypnoShroomOffset;
import game.entity.zombie.data.HealthThresholdToImpData;

import java.util.List;

public class GargantuarProperty extends ZombieProperty{
    private int armDropFraction;
    private boolean canBeFlickedOff;
    private boolean explodesWhenMowed;
    private boolean flickIsLaneRestricted;
    private AlmanacOffset almanacOffset;
    private int almanacScale;
    private HypnoShroomOffset hypnoShroomOffset;
    private int impApex;
    private float impFlightTime;
    private int impTargetColumn;
    private ImpType impType;
    private boolean isValidPinchTarget;
    private int minPosXThrowTarget;
    private boolean skipHeadDropState;
    private int smashDamage;
    private int smashDuration;
    private String soundOnAsh;
    private String SoundOnElectrocute;
    private String soundOnIdle;
    private String StaticArtImageAsset;
    private int throwImpDuration;
    private List<HealthThresholdToImpData> healthThresholdToImpAmmoLayers;


}

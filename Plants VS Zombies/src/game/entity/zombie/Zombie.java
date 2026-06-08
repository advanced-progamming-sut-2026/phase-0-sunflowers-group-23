package game.entity.zombie;

import app.enums.zombie.ZombieState;
import common.model.Position;

import common.model.Rect;
import game.entity.plant.Plant;
import game.entity.zombie.ability.ZombieAbility;
import game.world.GameWorld;

import java.util.List;

public class Zombie {
    private String alias;
    private ZombieHealth health;
    private double speed;
    private Position position;
    private int lane;
    private String groundTrack;
    private List<ZombieAbility> abilities;
    private GameWorld world;
    private ZombieState state;
    private Plant targetPlant;

    private Rect hitBox;
    private Rect attackRect;



}

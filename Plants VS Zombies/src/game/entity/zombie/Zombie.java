package game.entity.zombie;

import common.model.Position;

import game.entity.plant.Plant;
import game.entity.zombie.ability.ZombieAbility;
import game.entity.zombie.data.properties.Property;
import game.entity.zombie.strategy.attack.AttackStrategy;
import game.entity.zombie.strategy.movement.MovementStrategy;
import game.world.GameWorld;

import java.util.List;

public class Zombie {
    private double currentHealth;
    private MovementStrategy movementStrategy;
    private AttackStrategy attackStrategy;
    private Position position;
    private int lane;
    private List<ZombieAbility> abilities;
    private GameWorld world;
    private Plant targetPlant;
    private Property propertyData;



}

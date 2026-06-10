package game.entity.plant;

import app.enums.plant.PlantState;
import app.enums.plant.PlantType;
import common.model.Position;
import game.entity.plant.ability.PlantAbility;

import java.util.List;

// >>> Represents a planted plant inside game world.
public class Plant
{
    // -> Properties
    private PlantDefinition stats; // Static plant data
    private PlantHealth health; // Health container
    private PlantLevel level; // Upgrade progress
    private PlantFoodState plantFoodState; // Plant food status
    private Position position; // Current position
    private PlantState state; // Current life state
    private long plantedTick; // Tick when plant was planted

    private List<PlantAbility> abilities; // Attached abilities

    // -> Methods
    // Returns plant stats.
    public PlantDefinition getStats()
    {
        // TODO: implement
        return null;
    }

    // Returns plant type.
    public PlantType getType()
    {
        // TODO: implement
        return null;
    }

    // Returns current position.
    public Position getPosition()
    {
        // TODO: implement
        return null;
    }

    // Changes plant position.
    public void setPosition(Position position)
    {
        // TODO: implement
    }

    // Returns current health.
    public int getCurrentHealth()
    {
        // TODO: implement
        return 0;
    }

    // Applies damage to plant.
    public void takeDamage(int damage)
    {
        // TODO: implement
    }

    // Restores health.
    public void heal(int amount)
    {
        // TODO: implement
    }

    // Checks whether plant is alive.
    public boolean isAlive()
    {
        // TODO: implement
        return false;
    }

    // Returns current level.
    public int getLevel()
    {
        // TODO: implement
        return 0;
    }

    // Upgrades plant level.
    public void levelUp()
    {
        // TODO: implement
    }

    // Returns plant state.
    public PlantState getState()
    {
        // TODO: implement
        return null;
    }

    // Changes plant state.
    public void setState(PlantState state)
    {
        // TODO: implement
    }

    // Returns creation tick.
    public long getPlantTick()
    {
        // TODO: implement
        return 0;
    }

    // Returns all abilities.
    public List<PlantAbility> getAbilities()
    {
        // TODO: implement
        return null;
    }

    // Adds a new ability.
    public void addAbility(PlantAbility ability)
    {
        // TODO: implement
    }

    // Removes an ability.
    public void removeAbility(PlantAbility ability)
    {
        // TODO: implement
    }

    public int getAttackDamage() {
        if (stats == null) return 0;
        return stats.getAttackDamage();
    }

    public void setStats(PlantDefinition stats) {
        this.stats = stats;
    }

    public void setHealth(PlantHealth health) {
        this.health = health;
    }
}
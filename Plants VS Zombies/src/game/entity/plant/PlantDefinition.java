package game.entity.plant;


import app.enums.plant.*;
import game.entity.plant.ability.PlantAbility;

import java.util.List;
import java.util.Set;


// >>> Represents immutable plant configuration data.
public class PlantDefinition
{
    // -> Properties
    private PlantType type; // Plant type
    private PlantCategory category; // Plant category
    private int sunCost; // Planting sun cost
    private int maxHealth; // Maximum health
    private int cooldown; // Cooldown in ticks
    private PlantTags tags; // Plant tags
    private List<PlantAbility> abilities;
    private int attackDamage;

    // -> Methods
    // Returns plant type.
    public PlantType getType()
    {
        // TODO: implement
        return null;
    }

    // Returns category.
    public PlantCategory getCategory()
    {
        // TODO: implement
        return null;
    }

    // Returns planting cost.
    public int getSunCost()
    {
        // TODO: implement
        return 0;
    }

    // Returns maximum health.
    public int getMaxHealth()
    {
        // TODO: implement
        return 0;
    }

    // Returns cooldown.
    public int getCooldown()
    {
        // TODO: implement
        return 0;
    }

    // Returns plant tags.
    public PlantTags getTags()
    {
        // TODO: implement
        return null;
    }

    // Checks if plant owns a tag.
    public boolean hasTag(PlantTag tag)
    {
        // TODO: implement
        return false;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage) {
        this.attackDamage = attackDamage;
    }

    public List<PlantAbility> getAbilities()
    {
        return abilities;
    }
}
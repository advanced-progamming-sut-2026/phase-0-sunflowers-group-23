package game.service.plant;

import app.enums.plant.*;
import game.entity.plant.*;

public class PlantDefinitionBuilder
{
    private PlantType type;
    private PlantCategory category;
    private int sunCost;
    private int maxHealth;
    private int cooldown;
    private PlantTags tags;

    public PlantDefinitionBuilder type(
            PlantType type)
    {
        this.type = type;
        return this;
    }

    public PlantDefinitionBuilder category(
            PlantCategory category)
    {
        this.category = category;
        return this;
    }

    public PlantDefinitionBuilder sunCost(
            int sunCost)
    {
        this.sunCost = sunCost;
        return this;
    }

    public PlantDefinitionBuilder health(
            int maxHealth)
    {
        this.maxHealth = maxHealth;
        return this;
    }

    public PlantDefinitionBuilder cooldown(
            int cooldown)
    {
        this.cooldown = cooldown;
        return this;
    }

    public PlantDefinitionBuilder tags(
            PlantTags tags)
    {
        this.tags = tags;
        return this;
    }

    public PlantDefinition build()
    {
        // TODO
        return null;
    }
}
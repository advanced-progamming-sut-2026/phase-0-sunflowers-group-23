package game.entity.plant.registry;

import app.enums.plant.PlantType;
import game.entity.plant.PlantDefinition;

import java.util.HashMap;
import java.util.Map;

public final class PlantRegistry
{
    private static final Map<
            PlantType,
            PlantDefinition
            > DEFINITIONS =
            new HashMap<>();

    private PlantRegistry()
    {
    }

    public static void register(
            PlantDefinition definition)
    {
        DEFINITIONS.put(
                definition.getType(),
                definition
        );
    }

    public static PlantDefinition get(
            PlantType type)
    {
        return DEFINITIONS.get(type);
    }
}
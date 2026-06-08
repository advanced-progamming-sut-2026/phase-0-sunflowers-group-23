package game.entity.registry;

import game.entity.zombie.data.ZombieDefinition;

import java.util.HashMap;
import java.util.Map;

public class ZombieRegistry {
    private static final Map<
            String,
            ZombieDefinition
            > DEFINITIONS =
            new HashMap<>();

    public ZombieRegistry() {
    }

    public static void register(
            ZombieDefinition definition)
    {
        DEFINITIONS.put(
                definition.getAlias(),
                definition
        );
    }

    public static ZombieDefinition get(
            String type)
    {
        return DEFINITIONS.get(type);
    }
}

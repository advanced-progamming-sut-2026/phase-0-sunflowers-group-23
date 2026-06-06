package game.service.plant;

import app.enums.plant.PlantState;
import game.entity.plant.*;

public final class PlantFactory
{
    private PlantFactory()
    {
    }

    public static Plant create(
            PlantDefinition definition)
    {
        Plant plant = new Plant();

        plant.setStats(definition);

        plant.setHealth(
                new PlantHealth()
        );

        plant.setState(
                PlantState.ALIVE
        );

        return plant;
    }
}

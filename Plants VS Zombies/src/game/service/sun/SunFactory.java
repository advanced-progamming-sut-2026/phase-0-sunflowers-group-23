package game.service.sun;

import app.enums.sun.SunSourceType;
import app.enums.sun.SunType;
import common.model.Position;
import game.entity.sun.Sun;

// >>> Creates sun objects.
public final class SunFactory
{
    private SunFactory()
    {
    }

    public static Sun createSun(
            SunType type,
            SunSourceType sourceType,
            Position position)
    {
        // TODO: implement
        return null;
    }

    public static Sun createSkySun(Position position)
    {
        // TODO: implement
        return null;
    }

    public static Sun createPlantSun(
            Position position,
            SunType type)
    {
        // TODO: implement

        return null;
    }

    private static SunType rollSkySunType()
    {
        // TODO: implement

        return null;
    }
}
package game.entity.sun;

import app.enums.sun.SunSourceType;
import app.enums.sun.SunType;
import common.utils.Position;

// >>> Creates sun objects.
public final class SunFactory
{
    private SunFactory()
    {

    }

    // Creates random sky sun.
    public static Sun createSkySun(Position position)
    {
        // TODO: implement

        return null;
    }

    // Creates plant generated sun.
    public static Sun createPlantSun(Position position, SunType type)
    {
        // TODO: implement

        return null;
    }

    // Creates generic sun.
    public static Sun createSun(
            SunType type,
            SunSourceType sourceType,
            Position position)
    {
        // TODO: implement

        return null;
    }

    // Rolls sky sun type.
    private static SunType rollSkySunType()
    {
        // TODO: implement

        return null;
    }
}
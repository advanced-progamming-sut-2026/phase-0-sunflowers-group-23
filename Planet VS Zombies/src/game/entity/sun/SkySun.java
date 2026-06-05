package game.entity.sun;

import app.enums.sun.*;

// >>> Sun dropped from the sky.
public class SkySun extends Sun
{
    // -> Properties
    private long spawnTick; // Spawn time
    private long landingTick; // Landing time

    // -> Constructor

    public SkySun(SunType type,
                  Position position,
                  int value,
                  long spawnTick,
                  long landingTick)
    {
        this.type = type;
        this.position = position;
        this.value = value;

        this.spawnTick = spawnTick;
        this.landingTick = landingTick;

        this.state = SunState.DROPPING;
    }


    // -> Methods
    // Returns spawn tick.
    public long getSpawnTick()
    {
        // TODO: implement
        return spawnTick;
    }

    // Returns landing tick.
    public long getLandingTick()
    {
        // TODO: implement
        return landingTick;
    }

    // Determines whether sky sun can be collected.
    @Override
    public boolean isCollectable()
    {
        // TODO: implement
        return state == SunState.DROPPING
                || state == SunState.ON_GROUND;
    }
}
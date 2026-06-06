package game.entity.effect;

public abstract class TimedEffect
        extends Effect
{
    protected long startTick;
    protected long durationTicks;

    public boolean isExpired(long currentTick)
    {
        return currentTick >=
                startTick + durationTicks;
    }
}

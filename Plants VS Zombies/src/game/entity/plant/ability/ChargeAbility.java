package game.entity.plant.ability;

// >>> Ability that requires charging before activation.
public class ChargeAbility
        extends PassiveAbility
{
    // -> Properties
    private long chargeStartTick; // Charge start
    private long chargeDuration; // Required duration
    private boolean charged; // Charge state


    // -> Methods

    // Starts charging.
    public void startCharge()
    {
        // TODO: implement
    }

    // Stops charging.
    public void stopCharge()
    {
        // TODO: implement
    }

    // Returns charge status.
    public boolean isCharged()
    {
        // TODO: implement
        return false;
    }
}
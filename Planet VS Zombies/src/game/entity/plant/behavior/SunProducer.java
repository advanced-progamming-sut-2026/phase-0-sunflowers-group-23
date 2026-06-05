package game.entity.plant.behavior;

import game.entity.sun.Sun;

// >>> Implemented by plants capable of producing suns.
public interface SunProducer
{
    // Produces a new sun.
    Sun produceSun();

    // Checks whether production is possible.
    boolean canProduceSun();

    // Returns waiting uncollected sun.
    Sun getWaitingSun();
}
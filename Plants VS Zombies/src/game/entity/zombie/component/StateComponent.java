package game.entity.zombie.component;

import app.enums.zombie.ZombieState;
import common.model.Rect;

public class StateComponent {
    private ZombieState currentState;
    private Rect hitbox;
    private Rect attackBox;
}

/*
   TODO:
    currentSpeed -> Initialized from ZombieTemplate.speed
    hitBox -> Initialized from HitRect
    attackBox -> Initialized from AttackRect
 */

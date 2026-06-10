package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;

public class PoisonProjectile extends Projectile {
    private int damageOverTime;

    public PoisonProjectile(int damage, Position position, double speed) {
        super(damage, position, speed, ProjectileType.POISON);
        this.damageOverTime = damage / 2;
    }

    @Override
    public void move(long currentTick) {
        // TODO
    }

    @Override
    public void onHit() {
        // TODO
    }

    public int getDamageOverTime() {
        return damageOverTime;
    }
}
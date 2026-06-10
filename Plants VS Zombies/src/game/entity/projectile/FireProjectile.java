package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;

public class FireProjectile extends Projectile {
    private boolean meltsIce;

    public FireProjectile(int damage, Position position, double speed) {
        super(damage * 2, position, speed, ProjectileType.FIRE);
        this.meltsIce = true;
    }

    @Override
    public void move(long currentTick) {
        // TODO
    }

    @Override
    public void onHit() {
        // TODO
    }

    public boolean isMeltsIce() {
        return meltsIce;
    }
}
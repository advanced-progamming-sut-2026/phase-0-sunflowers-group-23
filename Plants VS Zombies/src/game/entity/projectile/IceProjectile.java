package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;

public class IceProjectile extends Projectile {
    private double slowMultiplier;

    public IceProjectile(int damage, Position position, double speed) {
        super(damage, position, speed, ProjectileType.ICE);
        this.slowMultiplier = 0.5;
    }

    @Override
    public void move(long currentTick) {
        // TODO
    }

    @Override
    public void onHit() {
        // TODO
    }

    public double getSlowMultiplier() {
        return slowMultiplier;
    }
}
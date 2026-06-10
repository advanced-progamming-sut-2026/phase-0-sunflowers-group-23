package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;

public class LobbedProjectile extends Projectile {
    private double arcHeight;

    public LobbedProjectile(int damage, Position position, double speed) {
        super(damage, position, speed, ProjectileType.LOB);
        this.arcHeight = 2.0;
    }

    @Override
    public void move(long currentTick) {
        // TODO
    }

    @Override
    public void onHit() {
        // TOD
    }

    public double getArcHeight() {
        return arcHeight;
    }
}
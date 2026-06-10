package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;

public class NormalProjectile extends Projectile {
    public NormalProjectile(int damage, Position position, double speed) {
        super(damage, position, speed, ProjectileType.NORMAL);
    }

    @Override
    public void move(long currentTick) {
        // TODO:
    }

    @Override
    public void onHit() {
        // TODO
    }
}
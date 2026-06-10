package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;

public class BowlingProjectile extends Projectile {
    private int bounceCount;
    private double currentAngle;

    public BowlingProjectile(int damage, Position position, double speed) {
        super(damage, position, speed, ProjectileType.BOWLING);
        this.bounceCount = 0;
        this.currentAngle = 0;
    }

    @Override
    public void move(long currentTick) {
        // TODO
    }

    @Override
    public void onHit() {
        // TODO
    }

    public int getBounceCount() {
        return bounceCount;
    }

    public void setBounceCount(int bounceCount) {
        this.bounceCount = bounceCount;
    }

    public double getCurrentAngle() {
        return currentAngle;
    }

    public void setCurrentAngle(double currentAngle) {
        this.currentAngle = currentAngle;
    }
}
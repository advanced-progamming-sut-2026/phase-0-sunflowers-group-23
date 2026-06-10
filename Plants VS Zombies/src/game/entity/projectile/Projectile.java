package game.entity.projectile;

import app.enums.projectile.ProjectileType;
import common.model.Position;
import game.entity.Entity;

public abstract class Projectile extends Entity {
    protected int damage;
    protected Position position;
    protected double speed;
    protected ProjectileType type;
    protected boolean active;

    public Projectile(int damage, Position position, double speed, ProjectileType type) {
        this.damage = damage;
        this.position = position;
        this.speed = speed;
        this.type = type;
        this.active = true;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public ProjectileType getType() {
        return type;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public abstract void move(long currentTick);
    public abstract void onHit();
}
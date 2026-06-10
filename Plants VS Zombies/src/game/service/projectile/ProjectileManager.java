package game.service.projectile;

import game.entity.projectile.Projectile;
import game.world.GameWorld;
import java.util.ArrayList;
import java.util.List;

public class ProjectileManager {
    private List<Projectile> projectiles;

    public ProjectileManager() {
        this.projectiles = new ArrayList<>();
    }

    public void addProjectile(Projectile projectile) {
        projectiles.add(projectile);
    }

    public void removeProjectile(Projectile projectile) {
        projectiles.remove(projectile);
    }

    public void updateAll(long currentTick, GameWorld world) {
        for (Projectile p : projectiles) {
            p.move(currentTick);
        }
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public void clear() {
        projectiles.clear();
    }
}
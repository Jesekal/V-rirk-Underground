package se.liu.jeska145.thegame.util;


import se.liu.jeska145.thegame.entities.Projectile;

/**
 * All entities that are able to collide with projectiles need to implement.
 * If the classes were implemented in a better way this would maybe not be needed.
 */
public interface ProjectileCollidable {
    void collideWith(Projectile p);
}


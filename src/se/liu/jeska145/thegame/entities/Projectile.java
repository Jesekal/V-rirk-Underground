package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.Direction;

import java.awt.*;

/**
 * Projectile is an abstract class that includes all types of projectiles that are fired by entities in the game.
 *
 * @author jeska145
 * @version 1.0
 */
public abstract class Projectile extends Entity
{
    protected float angle = 0;
    protected float speed = 0;
    protected boolean friendly = false;
    protected boolean active;


    protected Projectile(final int x, final int y, final int width, final int height, final Color color, final float angle, final float speed, final boolean friendly)
    {
	super(x, y, width, height, color);
	this.angle = angle;
	this.speed = speed;
	this.friendly = friendly;
	this.active = true;
    }

    public abstract void update();

    public boolean isFriendly() {
	return friendly;
    }

    public void turn(float angle) {
	angle += this.angle;
    }

    public boolean isActive() {
	return active;
    }

    /**
     * Logic for when the projectile collides with a wall
     *
     * @param direction The wall it hit. (ex: Left means it collided with the leftside of the room)
     */
    public abstract void borderCollision(Direction direction);

    /**
     * Logic for when the projectile collides with another entity.
     *
     * @param other The thing that the projectile collided with
     */
    public abstract void entityCollision(Entity other);
}

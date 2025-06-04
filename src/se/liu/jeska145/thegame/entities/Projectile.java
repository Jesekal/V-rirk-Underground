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
    protected float angle;
    protected float speed;
    protected boolean friendly;
    protected boolean active;
    protected int damage;


    protected Projectile(final int x, final int y, final int width, final int height, final Color color, final float angle, final float speed,
			 final boolean friendly, final int damage)
    {
	super(x, y, width, height, color);
	this.angle = angle;
	this.speed = speed;
	this.friendly = friendly;
	this.active = true;
	this.damage = damage;
    }

    public int getDamage() {
	return damage;
    }

    public abstract void update();

    public boolean isFriendly() {
	return friendly;
    }

    public boolean isActive() {
	return active;
    }

    /**
     * Logic for when the projectile collides with a wall
     *
     * @param direction The wall it hit. (ex: Left means it collided with the leftside of the room)
     */
    public abstract void handleBorderCollision(Direction direction);

    /**
     * Logic for when the projectile collides with another entity.
     *
     * @param other The thing that the projectile collided with
     */
    public abstract void handleEntityCollision();
}

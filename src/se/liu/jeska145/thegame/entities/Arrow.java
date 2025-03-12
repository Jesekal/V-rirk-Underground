package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.Direction;

import java.awt.*;

/**
 * Arrow is the most common projectile. It travels through the air and damages its targets on contact.
 *
 * @author jeska145
 * @version 1.0
 */
public class Arrow extends Projectile
{
    private int damage = 0;
    private int pierce = 0;
    private int bounces = 0;

    /**
     * Creates an instace of arrow
     *
     * @param x	x-coordinate for arrow
     * @param y y-cordinate for arrow
     * @param width width of the arrow in pixels
     * @param height heigth of arrow in pixels
     * @param color color of the arrow
     * @param speed speed in pixels/tick
     * @param angle travel angle of the arrow
     * @param friendly tells if the arrow belongs to the player or enemy
     * @param damage damage the arrow deals to the target it hits
     */
    public Arrow(final int x, final int y, final int width, final int height, final Color color, final int speed, final float angle,
		 final boolean friendly, final int damage, final int pierce, final int bounces) {
	super(x, y, width, height, color, angle, speed, friendly);
	this.damage = damage;
	this.pierce = pierce;
	this.bounces = bounces;
    }

    /**
     * Should be called each tick. Makes arrow travel in direction of its angle
     */
    @Override public void update() {
	int newX = getX() + (int) ( Math.cos(angle) * speed);
	int newY = getY() + (int) ( Math.sin(angle) * speed);

	setPosition(newX, newY);
    }

    /**
     * handles collisions between self and border of room
     */
    @Override public void borderCollision(Direction direction) {
	System.out.println("direction = " + direction + ", bouncec: " + this.bounces);
	this.bounces--;
	if (bounces < 0) {
	    this.active = false;
	}
	switch (direction) {
	    case UP:
	    case DOWN:
		this.angle *= -1;
		break;
	    case LEFT:
	    case RIGHT:
		this.angle = (float) Math.PI - this.angle;
		break;
	}
    }

    /**
     * handles collision between self and other entities
     * @param other the entity that the arrow collided with
     */
    @Override public void entityCollision(final Entity other) {
	if(isFriendly()) {
	    //Friendly arrow should only collide with enemies
	    if (other instanceof Enemy) {
		((Enemy) other).setDead(true);
		this.pierce--;
		if (this.pierce <= 0) {
		    this.active = false;
		}
	    }
	}
	else if (other instanceof Player) {
	    ((Player) other).changeHp(-damage);
	    this.active = false;
	}
	//All other entities, do not collide

    }

}

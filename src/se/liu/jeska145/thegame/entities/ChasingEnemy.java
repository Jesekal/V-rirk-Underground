package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;

import java.awt.*;

/**
 * Chasingenemy is a simple enemy that travels toward the player and damages it on contact.
 *
 * @author jeska145
 * @version 1.0
 */
public class ChasingEnemy extends Enemy implements AngleGetter
{
    private int speed;

    /**
     * Creates an instance of chasingenemy in the room
     * @param x the x-cord of the enemy in pixels
     * @param y	the y-cord of the enemy in pixels
     * @param width the width of the enemy in pixels
     * @param height the height of the eneym in pixels
     * @param color the color of the enemy
     * @param damage the damage the enemy does per tick when in contact with player
     */
    public ChasingEnemy(int x, int y, int width, int height, Color color, int damage) {
	super(x, y, width, height, color, damage);
	this.speed = 3;
	this.health = 1;
    }

    /**
     * Makes the enemy travel towards the player. Should be called every tick
     *
     * @param playerX Targets (the player) x-position in the room in pixels
     * @param playerY Targets (the player) y-position in the room in pixels
     */
    @Override public void update(final int playerX, final int playerY) {
	int xDiff = playerX - getX();
	int yDiff = playerY - getY();

	double dist = Math.sqrt(xDiff * xDiff + yDiff * yDiff);		//pythagoras

	if (dist == 0) {
	    return;
	}
	if (dist < speed) {	//if within range, don't overmove
	    setPosition(playerX, playerY);
	    return; 	//break
	}

	float angle = getAngle(playerX, playerY);

	int newX = (int) Math.round(getX() + Math.cos(angle) * speed);
	int newY = (int) Math.round(getY() + Math.sin(angle) * speed);



	setPosition(newX, newY);

    }
}

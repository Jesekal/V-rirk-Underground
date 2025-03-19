package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.EntityType;

import java.awt.*;

/**
 * Powerups spawn in diffrent rooms and enhance the players
 */
public class Powerup extends Entity
{
    private EntityType type;
    private boolean active;

    /**
     * hejsan alla
     *
     * @param x      the x-coordinate of the entity
     * @param y      the y-coordinate of the entity
     * @param width  the width of the entity
     * @param height the height of the entity
     * @param color  the color of the entity
     */
    public Powerup(final int x, final int y, final int width, final int height, final Color color, final EntityType type) {
	super(x, y, width, height, color);
	this.type = type;
	this.active = true;
    }

    public EntityType getType() {
	return type;
    }

    public boolean isActive() {
	return active;
    }

    public void setActive(final boolean active) {
	this.active = active;
    }
}

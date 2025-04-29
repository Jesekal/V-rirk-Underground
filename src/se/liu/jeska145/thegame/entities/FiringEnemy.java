package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.world.Room;

import java.awt.*;

/**
 * FiringEnemy is a type of enemy that launces projectiles towards the player with even intervals
 */
public class FiringEnemy extends Enemy implements AngleGetter
{
    static final private int MAX_FIRE_COOLDOWN = 50;
    private int fireCooldown = MAX_FIRE_COOLDOWN;
    private Room room;

    /**
     * Creates an instance of FiringEnemy
     *
     * @param x	X-cord for enemy
     * @param y X-cord for enemy
     * @param width width of enemy
     * @param height height of enemy
     * @param color color of enemy
     * @param damage to be implemented, set as any integer
     * @param room the room the enemy is located in
     */
    public FiringEnemy(final int x, final int y, final int width, final int height, final Color color, final int damage, final Room room) {
	super(x, y, width, height, color, damage, 2);
	this.room = room;
    }

    private void reduceFireCooldown() {
	fireCooldown--;
    }

    private void shoot(final int x, final int y) {
	float targetAngle = getAngle(x, y);
	int xPos = getX() + getWidth() / 2 + (int) ( Math.cos(targetAngle) * getWidth());
	int yPos = getY() + getHeight() / 2 + (int) ( Math.sin(targetAngle) * getHeight());
	this.room.createProjectileAtPosition(EntityType.EVIL_ARROW, xPos, yPos, targetAngle);
    }

    /**
     * Continuesly launches projectiles towards the player with a cooldown
     *
     * @param playerX the targets (the player) x-position
     * @param playerY the targets (the player) y-position
     */
    @Override public void update(final int playerX, final int playerY) {
	reduceFireCooldown();
	if (fireCooldown <= 0) {
	    shoot(playerX, playerY);
	    fireCooldown = MAX_FIRE_COOLDOWN;
	}
    }


}

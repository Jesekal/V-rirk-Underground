package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;
import se.liu.jeska145.thegame.util.BossKillListener;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.world.Room;

import java.awt.*;

/**
 * A boss that shoots homing projectile towards the player in timed intervalls
 *
 * @author jeska145
 */
public class HomingProjectileBoss extends Enemy implements AngleGetter
{
    static final private int MAX_FIRE_COOLDOWN = 25;
    static final private int DC_MODIFIER = 2;
    private int fireCooldown = MAX_FIRE_COOLDOWN * 2;
    private Room room;
    private BossKillListener bossKillListener = null;

    public HomingProjectileBoss(final int x, final int y, final int width, final int height, final Color color, final int dc, final Room room) {
	super(x, y, width, height, color, dc/DC_MODIFIER, dc/DC_MODIFIER);
	this.room = room;
    }

    public void setBossKillListener(final BossKillListener bossKillListener) {
	this.bossKillListener = bossKillListener;
    }

    private void reduceFireCooldown() {
	fireCooldown--;
    }

    private void shoot(final int x, final int y) {
	float targetAngle = getAngle(x, y);
	float shotAngleOffsett = 0.8f;
	int xPos = getX() + getWidth() / 2 + (int) ( Math.cos(targetAngle) * getWidth());
	int yPos = getY() + getHeight() / 2 + (int) ( Math.sin(targetAngle) * getHeight());
	this.room.createProjectileAtPosition(EntityType.HOMING_PROJECTILE, xPos, yPos, targetAngle + shotAngleOffsett);
	this.room.createProjectileAtPosition(EntityType.HOMING_PROJECTILE, xPos, yPos, targetAngle);
	this.room.createProjectileAtPosition(EntityType.HOMING_PROJECTILE, xPos, yPos, targetAngle - shotAngleOffsett);
    }

    /**
     * Shoots 3 homing shots towards the player every 50th tick
     *
     * @param playerX the position of the target (the player) in x-axis
     * @param playerY the position of the target (the player) in y-axis
     */
    @Override public void update(final int playerX, final int playerY) {
	reduceFireCooldown();
	if (fireCooldown <= 0) {
	    shoot(playerX, playerY);
	    fireCooldown = MAX_FIRE_COOLDOWN;
	}
    }

    @Override protected void setDead(final boolean dead) {
	super.setDead(dead);
	if (bossKillListener != null) {
	    bossKillListener.onBossKill();
	}
    }
}

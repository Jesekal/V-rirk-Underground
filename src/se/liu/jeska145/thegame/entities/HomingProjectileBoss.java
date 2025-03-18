package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.world.Room;

import java.awt.*;

public class HomingProjectileBoss extends Enemy implements AngleGetter
{
    private int fireCooldown = 50;
    private int maxFireCooldown = 25;
    private Room room = null;

    public HomingProjectileBoss(final int x, final int y, final int width, final int height, final Color color, final int damage, final Room room) {
	super(x, y, width, height, color, damage);
	this.room = room;
    }

    private void reduceFireCooldown() {
	fireCooldown--;
    }

    private void shoot(final int x, final int y) {
	float targetAngle = getAngle(x, y);
	int xPos = getX() + getWidth() / 2 + (int) ( Math.cos(targetAngle) * getWidth());;
	int yPos = getY() + getHeight() / 2 + (int) ( Math.sin(targetAngle) * getHeight());
	this.room.createProjectileAtPosition(EntityType.HOMING_PROJECTILE, xPos, yPos, targetAngle);
    }

    @Override public void update(final int playerX, final int playerY) {
	reduceFireCooldown();
	if (fireCooldown <= 0) {
	    shoot(playerX, playerY);
	    fireCooldown = maxFireCooldown;
	}
    }


}

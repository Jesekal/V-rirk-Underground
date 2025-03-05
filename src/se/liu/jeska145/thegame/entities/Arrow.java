package se.liu.jeska145.thegame.entities;

import java.awt.*;

public class Arrow extends Projectile
{
    public Arrow(final int x, final int y, final int width, final int height, final Color color, final int speed, final float angle, final boolean friendly) {
	super(x, y, width, height, color, angle, speed, friendly);
    }

    @Override public void update() {
	int newX = getX() + (int) ( Math.cos(angle) * speed);
	int newY = getY() + (int) ( Math.sin(angle) * speed);

	setPosition(newX, newY);
    }

    @Override public void borderCollision() {
	this.active = false;
    }

    @Override public void entityCollision(final Entity other) {
	if (other instanceof Enemy) {
	    ((Enemy) other).setDead(true);
	    this.active = false;
	}
    }

}

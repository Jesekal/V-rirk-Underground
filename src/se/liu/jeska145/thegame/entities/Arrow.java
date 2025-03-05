package se.liu.jeska145.thegame.entities;

import java.awt.*;

public class Arrow extends Projectile
{
    private int damage = 0;
    public Arrow(final int x, final int y, final int width, final int height, final Color color, final int speed, final float angle,
		 final boolean friendly, final int damage) {
	super(x, y, width, height, color, angle, speed, friendly);
	this.damage = damage;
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
	if(isFriendly()) {
	    if (other instanceof Enemy) {
		((Enemy) other).setDead(true);
		this.active = false;
	    }
	}
	else {
	    if (other instanceof Player) {
		((Player) other).changeHp(-damage);
		this.active = false;
	    }
	}

    }

}

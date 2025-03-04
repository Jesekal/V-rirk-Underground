package se.liu.jeska145.theGame;

import java.awt.*;

public class Arrow extends Projectile
{
    public Arrow(final int x, final int y, final int width, final int height, final Color color, final int speed, final float angle, final boolean friendly) {
	super(x, y, width, height, color, angle, speed, friendly);
    }

    @Override public void update() {
	x += (int) ( Math.cos(angle) * speed);
	y += (int) ( Math.sin(angle) * speed);
    }

    @Override public void borderCollision() {
	this.active = false;
    }

    @Override public void entityCollision(final Entity other) {

    }

}

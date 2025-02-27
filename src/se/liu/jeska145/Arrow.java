package se.liu.jeska145;

import java.awt.*;

public class Arrow extends Projectile
{
    private int speed;
    private float angle;
    public Arrow(final int x, final int y, final int speed, final float angle, final boolean friendly) {
	super(x, y, speed, angle, friendly);
    }

    @Override public void update() {
	x += (int) Math.cos(angle) * speed;
	y += (int) Math.sin(angle) * speed;
    }

    @Override public void borderCollision() {

    }

    @Override public void entityCollision(final Entity other) {

    }

}

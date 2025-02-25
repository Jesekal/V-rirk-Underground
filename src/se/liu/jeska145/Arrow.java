package se.liu.jeska145;

import java.awt.*;

public class Arrow extends Entity
{
    private int speed;
    private float angle;
    public Arrow(final int x, final int y, final int width, final int height, final Color color, final int speed, final float angle) {
	super(x, y, width, height, color);
	this.speed = speed;
	this.angle = angle;
    }

    public void update() {
	x += (int) Math.cos(angle) * speed;
	y += (int) Math.sin(angle) * speed;
    }

}

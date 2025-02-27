package se.liu.jeska145;

import java.awt.*;

public abstract class Projectile extends Entity
{
    private float angle = 0;
    private float speed = 0;
    private boolean friendly = false;

    protected Projectile(final int x, final int y, final float angle, final float speed, final boolean friendly)
    {
	super(x, y);
	this.angle = angle;
	this.speed = speed;
	this.friendly = friendly;
	this.width = 10;
	this.height = 10;
    }

    public abstract void update();

    public void turn(float angle) {
	angle += this.angle;
    }

    public abstract void borderCollision();

    public abstract void entityCollision(Entity other);
}

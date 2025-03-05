package se.liu.jeska145.thegame.entities;

import java.awt.*;

public abstract class Projectile extends Entity
{
    protected float angle = 0;
    protected float speed = 0;
    protected boolean friendly = false;
    protected boolean active;


    protected Projectile(final int x, final int y, final int width, final int height, final Color color, final float angle, final float speed, final boolean friendly)
    {
	super(x, y, width, height, color);
	this.angle = angle;
	this.speed = speed;
	this.friendly = friendly;
	this.active = true;
    }

    public abstract void update();

    public boolean isFriendly() {
	return friendly;
    }

    public void turn(float angle) {
	angle += this.angle;
    }

    public boolean isActive() {
	return active;
    }

    public abstract void borderCollision();

    public abstract void entityCollision(Entity other);
}

package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;
import se.liu.jeska145.thegame.util.Direction;

import java.awt.*;
import java.util.Objects;

/**
 *Homingprojectile is the projectile of one of the bss that has a homing effect on the player
 *
 * @author jeska145
 */
public class HomingProjectile extends Projectile implements AngleGetter
{
    private Player target = null;
    private int damage = 10;
    public HomingProjectile(final int x, final int y, final int width, final int height, final Color color, final float angle,
			       final float speed, final boolean friendly, final Player target)
    {
	super(x, y, width, height, color, angle, speed, friendly);
	this.target = target;
    }
    @Override
    public void update() {
	if (target != null) {
	    float targetAngle = normalizeAngle(getAngle(target.getX(), target.getY()));
	    float angleDifference = targetAngle - this.angle;
	    float turnRate = 0.04f;

	    if (Math.abs(angleDifference) < turnRate) {
		this.angle = targetAngle;
	    }
	    else if (angleDifference > 0) {
		this.angle += turnRate;
	    }
	    else {
		this.angle -= turnRate;
	    }
	}

	int newX = (int)(getX() + Math.cos(this.angle) * speed);
	int newY = (int)(getY() + Math.sin(this.angle) * speed);
	setPosition(newX, newY);
    }


    @Override public void handleBorderCollision(final Direction direction) {
	this.active = false;
    }

    @Override public void handleEntityCollision(final Entity other) {
	if (Objects.equals(other, target)) {
	    this.active = false;
	    target.changeHp(-damage);
	}
    }

    private float normalizeAngle(float angle) {
	while (angle < -Math.PI) angle += (float) (2 * Math.PI);
	while (angle > Math.PI) angle -= (float) (2 * Math.PI);
	return angle;
    }
}

package se.liu.jeska145;

import java.awt.*;

public class ChasingEnemy extends Enemy
{
    private int speed;

    public ChasingEnemy(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, width, height, color);
	this.speed = 3;
	setDamage(1);
    }

    @Override public void update(final int playerX, final int playerY) {
	int xDiff = playerX - getX();
	int yDiff = playerY - getY();

	double dist = Math.sqrt(xDiff * xDiff + yDiff * yDiff);		//pythagoras

	if (dist == 0) {
	    return;
	}
	if (dist < speed) {	//if within range, don't overmove
	    setPosition(playerX, playerY);
	    return; 	//break
	}
	double xDir = xDiff / dist;
	double yDir = yDiff / dist;

	int newX = (int) Math.round(getX() + 5 * xDir);
	int newY = (int) Math.round(getY() + 5 * yDir);

	setPosition(newX, newY);

    }
}

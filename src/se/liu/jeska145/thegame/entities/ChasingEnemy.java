package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;

import java.awt.*;

public class ChasingEnemy extends Enemy implements AngleGetter
{
    private int speed;

    public ChasingEnemy(int x, int y, int width, int height, Color color, int damage) {
	super(x, y, width, height, color, damage);
	this.speed = 3;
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

	float angle = getAngle(playerX, playerY);

	int newX = (int) Math.round(getX() + Math.cos(angle) * speed);
	int newY = (int) Math.round(getY() + Math.sin(angle) * speed);



	setPosition(newX, newY);

    }
}

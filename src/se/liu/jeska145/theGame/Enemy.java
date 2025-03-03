package se.liu.jeska145.theGame;

import java.awt.*;

public abstract class Enemy extends Entity
{
    protected int damage;
    protected Enemy(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y);
	this.width = width;
	this.height = height;
	this.color = color;
    }


    public abstract void update(int playerX, int playerY);

    public int getDamage() {
	return damage;
    }

    public void setDamage(final int damage) {
	this.damage = damage;
    }
}

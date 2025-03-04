package se.liu.jeska145.theGame;

import java.awt.*;

public abstract class Enemy extends Entity
{
    protected int damage;

    public Enemy(int x, int y, int width, int height, Color color, int damage) {
	super(x, y, width, height, color);
	this.damage = damage;
    }


    public abstract void update(int playerX, int playerY);

    public int getDamage() {
	return damage;
    }

    public void setDamage(final int damage) {
	this.damage = damage;
    }
}

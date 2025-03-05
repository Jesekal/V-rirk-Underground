package se.liu.jeska145.thegame.entities;

import java.awt.*;

/**
 * Enemy is an abstract class for all enemies in the game.
 * All type of enemies, including bosses are an extension of enemy.
 *
 * @author jeska145
 * @version 1.0
 */
public abstract class Enemy extends Entity
{
    protected int damage;
    protected boolean dead;


    protected Enemy(int x, int y, int width, int height, Color color, int damage) {
	super(x, y, width, height, color);
	this.damage = damage;
	this.dead = false;
    }


    public abstract void update(int playerX, int playerY);

    public int getDamage() {
	return damage;
    }

    public void setDamage(final int damage) {
	this.damage = damage;
    }

    public boolean isDead() {
	return dead;
    }

    public void setDead(final boolean dead) {
	this.dead = dead;
    }
}

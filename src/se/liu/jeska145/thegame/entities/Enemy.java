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
    protected int health = 0;


    protected Enemy(int x, int y, int width, int height, Color color, int damage, int health) {
	super(x, y, width, height, color);
	this.health = health;
	this.damage = damage;
	this.dead = false;
    }

    /**
     * The function that gets called every tick for each instance of each type of enemy
     *
     * @param playerX the position of the target (the player) in x-axis
     * @param playerY the position of the target (the player) in y-axis
     */
    public abstract void update(int playerX, int playerY);

    public int getDamage() {
	return damage;
    }

    /**
     * Sets the the amount of damage the enemy is which each attack.
     * @param damage damage per hit.
     */
    public void setDamage(final int damage) {
	this.damage = damage;
    }

    public boolean isDead() {
	return dead;
    }

    protected void setDead(final boolean dead) {
	this.dead = dead;
    }

    /**
     * Damages the enemy
     * @param damage hom much
     */
    public void damage(final int damage) {
	this.health -= damage;
	System.out.println("damage taken = " + damage + " health = " + health);
	if (this.health <= 0) {
	    setDead(true);
	}
    }
}

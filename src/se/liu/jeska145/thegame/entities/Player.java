package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.util.GameOverListener;
import se.liu.jeska145.thegame.util.ProjectileProperties;
import se.liu.jeska145.thegame.world.Room;

import java.util.List;
import java.util.ArrayList;
import java.awt.*;

/**
 * The player is the block that the user is controlling.
 * It can shoot, take damage and travel in and between rooms.
 */
public class Player extends Entity implements AngleGetter
{
    private final static int INITIAL_MAX_HP = 100;
    private final static int INITIAL_MAX_FIRE_COOLDOWN = 64;
    private final ProjectileProperties initialProjectileProperties = new ProjectileProperties(1, 0);
    private int hp = INITIAL_MAX_HP;
    private int maxHp = INITIAL_MAX_HP;
    private Room room = null;
    private int fireCooldown = 0;
    private int maxFireCooldown = INITIAL_MAX_FIRE_COOLDOWN;
    private ProjectileProperties arrowProperties = initialProjectileProperties;
    private List<GameOverListener> gameOverListeners = new ArrayList<>();

    /***
     * Create new player at specific location
     *
     * @param x The x-cord for the player
     * @param y The y-cord for the player
     * @param width The width of the player
     * @param height The height of the player
     * @param color The color of the player
     */
    public Player(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, width, height, color);
    }

    public ProjectileProperties getArrowProperties() {
	return arrowProperties;
    }

    public int getMaxHp() {
	return maxHp;
    }

    public void setMaxHp(final int maxHp) {
	this.maxHp = maxHp;
    }

    public void setArrowProperties(final ProjectileProperties arrowProperties) {
	this.arrowProperties = arrowProperties;
    }

    public int getSpeed() {
	final int speed = 6;
	return speed;
    }

    public int getHp() {
	return hp;
    }

    public void setHp(final int hp) {
	this.hp = hp;
    }

    public void setRoom(final Room room) {
	this.room = room;
    }

    public void update() {
	this.fireCooldown--;
    }

    public void reset() {
	this.maxHp = INITIAL_MAX_HP;
	this.maxFireCooldown = INITIAL_MAX_FIRE_COOLDOWN;
	this.hp = maxHp;
	this.fireCooldown = 0;
	this.arrowProperties = initialProjectileProperties;
    }

    public void addGameOverListener(GameOverListener listener) {
	gameOverListeners.add(listener);
    }

    private void notifyGameOverListeners() {
	for (GameOverListener listener : gameOverListeners) {
	    listener.gameOver();
	}
    }

    public void pickUpPowerup(Powerup powerup) {
	EntityType type = powerup.getType();
	ProjectileProperties currentProperties = this.getArrowProperties();
	switch (type) {
	    case ATTACKSPEED_POWERUP:
		if (maxFireCooldown > 1) {
		    this.maxFireCooldown /= 2;
		}
		fireCooldown = 0;	//reset shooting cooldown
		break;
	    case PIERCING_POWERUP:
		int newPierce = currentProperties.getPierce() + 1;
		currentProperties.setPierce(newPierce);
		setArrowProperties(currentProperties);
		break;
	    case BOUNCER_POWERUP:
		int newBounce = currentProperties.getBounces() + 1;
		currentProperties.setBounces(newBounce);
		setArrowProperties(currentProperties);
		break;
	    case HP_POWERUP:
		final int hpIncrease = 50;
		setMaxHp(getMaxHp() + hpIncrease);
		setHp(getMaxHp());
		break;
	}
    }
    /**
     * Asks the current room to create a projectile at the players position
     * aimed at a specific target
     *
     * @param targetX Is where the target of the shot is located at in x-axis
     * @param targetY Is where the target of the shot is located at in y-axis
     */
    public void shoot(final int targetX, final int targetY) {
	if (fireCooldown <= 0) {
	    float targetAngle = getAngle(targetX, targetY);
	    int xPos = getX() + getWidth() / 2 + (int) ( Math.cos(targetAngle) * getWidth());
	    int yPos = getY() + getHeight() / 2 + (int) ( Math.sin(targetAngle) * getHeight());
	    this.room.createProjectileAtPosition(EntityType.FRIENDLY_ARROW, xPos, yPos, targetAngle);
	    fireCooldown = maxFireCooldown;
	}
    }

    /**
     * Change the hitpoint of the player. (player max hp is typically 100)
     * Values below 0 damage the player while values above 0 heal
     *
     * @param changeAmount How much the hp should change
     */
    public void changeHp(final int changeAmount) {
	hp += changeAmount;
	if (hp <= 0) {
	    System.out.println("Död, gameover");
	    notifyGameOverListeners();
	}
    }


}

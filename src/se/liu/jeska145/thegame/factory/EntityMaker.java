package se.liu.jeska145.thegame.factory;

import se.liu.jeska145.thegame.entities.FiringEnemy;
import se.liu.jeska145.thegame.entities.HomingProjectile;
import se.liu.jeska145.thegame.entities.HomingProjectileBoss;
import se.liu.jeska145.thegame.entities.Powerup;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.entities.Arrow;
import se.liu.jeska145.thegame.entities.ChasingEnemy;
import se.liu.jeska145.thegame.entities.Enemy;
import se.liu.jeska145.thegame.entities.Projectile;
import se.liu.jeska145.thegame.util.ProjectileProperties;
import se.liu.jeska145.thegame.world.Room;

import java.awt.*;
/**
 * Factoryclass that creates diffrent entities for the game.
 * Handles creation based on given type.
 *
 * @author jeska145
 * @version 1.0
 */
public class EntityMaker
{
    private Room room;
    /**
     * Create new instance of {@code EntityMaker}
     *
     * @param room a reference to the room the entitymaker belongs to
     */
    public EntityMaker(final Room room) {
	this.room = room;
    }

    /**
     * Create new enemy at specific position by given type.
     *
     * @param type Type of enemy to create
     * @param x X-cord in current room where enemy will be placed.
     * @param y Y-cord in current room where enemy will be placed.
     * @return New instance of {@link Enemy}.
     * @throws IllegalArgumentException If type is not a recognized Enemy
     */
    public Enemy createEnemyAtPosition(final EntityType type, final int x, final int y) throws IllegalArgumentException {
	Enemy e;
	switch (type) {
	    case CHASING_ENEMY:
		e = new ChasingEnemy(x, y, 10, 10, Color.YELLOW, 2);
		break;
	    case FIRING_ENEMY:
		e = new FiringEnemy(x, y, 15, 15, Color.ORANGE, 2, room);
		break;
	    case HOMING_PROJECTILE_BOSS:
		e = new HomingProjectileBoss(x,y, 50, 50, Color.RED, 5, room);
		break;
	    default:
		throw new IllegalArgumentException(type + " is not a valid enemy");
	}
	return e;
    }

    public HomingProjectileBoss createBossAtPosition(final int x, final int y, final int dc) throws IllegalArgumentException {
	return new HomingProjectileBoss(x,y, 50, 50, Color.RED, dc, room);
    }

    /**
     * Create new projectile with direction and position by given type.
     *
     * @param type Type of projectile to create
     * @param x X-cord in current room where projectile will be placed.
     * @param y Y-cord in current room where projectile will be placed.
     * @return New instance of {@link Projectile}.
     * @throws IllegalArgumentException If type is not a recognized Projectile
     */
    public Projectile createProjectileAtPosition(final EntityType type, final int x, final int y, final float angle) throws IllegalArgumentException {
	Projectile p;
	final int size = 4;
	final int offset = size/2;
	switch (type) {
	    case FRIENDLY_ARROW:
		ProjectileProperties properties = this.room.getProjectileProperties();
		int pierce = properties.getPierce();
		int bounces = properties.getBounces();
		p = new Arrow(x - offset, y - offset, size, size, Color.CYAN, 10, angle, true, 1, pierce, bounces);
		break;
	    case EVIL_ARROW:
		p = new Arrow(x- offset, y- offset, size, size, Color.RED, 10, angle, false, 5, 1, 0);
		break;
	    case HOMING_PROJECTILE:
		p = new HomingProjectile(x - offset, y - offset, size, size, Color.RED, angle, 10, false, room.getPlayer(), 10);
		break;
	    default:
		throw new IllegalArgumentException(type + " is not a valid projectile");
	}
	return p;
    }

    public Powerup createPowerupAtPosition(final EntityType type, final int x, final int y) throws IllegalArgumentException {
	Color color;
	final int size = 8;
	switch (type) {
	    case ATTACKSPEED_POWERUP:
		color = Color.GREEN;
		break;
	    case PIERCING_POWERUP:
		color = new Color(100, 255, 255);
		break;
	    case BOUNCER_POWERUP:
		color = Color.BLUE;
		break;
	    case HP_POWERUP:
		color = new Color(255, 255, 255);
		break;
	    default:
		throw new IllegalArgumentException(type + " is not a valid powerup");
	}
	Powerup p = new Powerup(x, y, size, size, color, type);
	return p;
    }



}

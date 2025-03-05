package se.liu.jeska145.thegame.factory;

import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.entities.Arrow;
import se.liu.jeska145.thegame.entities.ChasingEnemy;
import se.liu.jeska145.thegame.entities.Enemy;
import se.liu.jeska145.thegame.entities.Projectile;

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

    /**
     * Create new instance of {@code EntityMaker}
     */
    public EntityMaker() {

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
	Enemy e = null;
	switch (type) {
	    case CHASING_ENEMY:
		e = new ChasingEnemy(x, y, 10, 10, Color.YELLOW, 2);
		break;
	    default:
		throw new IllegalArgumentException(type + " is not a valid enemy");
	}
	return e;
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
	Projectile p = null;
	int size = 4;
	int offset = size/2;
	switch (type) {
	    case ARROW:
		p = new Arrow(x - offset, y - offset, size, size, Color.CYAN, 10, angle, true);
		break;
	    default:
		throw new IllegalArgumentException(type + " is not a valid projectile");
	}
	return p;
    }


}

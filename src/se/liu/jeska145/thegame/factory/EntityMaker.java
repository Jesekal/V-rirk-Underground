package se.liu.jeska145.thegame.factory;

import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.entities.Arrow;
import se.liu.jeska145.thegame.entities.ChasingEnemy;
import se.liu.jeska145.thegame.entities.Enemy;
import se.liu.jeska145.thegame.entities.Projectile;

import java.awt.*;

public class EntityMaker
{

    public EntityMaker() {

    }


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

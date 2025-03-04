package se.liu.jeska145.theGame;

import java.awt.*;

public class EntityMaker
{

    public EntityMaker() {

    }


    public Entity createEntityAtPosition(final EntityType type,final int x, final int y) {
	Entity e = null;
	switch (type) {
	    case CHASING_ENEMY:
		e = new ChasingEnemy(x, y, 10, 10, Color.YELLOW, 2);
	}
	return e;
    }
}

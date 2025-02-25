package se.liu.jeska145;

import java.awt.*;

public abstract class Enemy extends Entity
{
    public Enemy(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, width, height, color);
    }


    public abstract void update(int playerX, int playerY);
}

package se.liu.jeska145;

import java.awt.*;

public class Room
{
    private int height;
    private int width;
    private Color color;

    public Room(final int width, final int height, final Color color) {
	this.height = height;
	this.width = width;
	this.color = color;
    }

    public int getHeight() {
	return height;
    }

    public int getWidth() {
	return width;
    }

    public Color getColor() {
	return color;
    }

    private boolean isBorderCollison(Entity body) {
	return body.getX() < 0 || body.getY() < 0 ||
	       body.getX() + body.getWidth() > width ||
	       body.getY() + body.getHeight() > height;
    }
}

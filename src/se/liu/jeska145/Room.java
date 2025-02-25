package se.liu.jeska145;

import java.awt.*;

public class Room
{
    private int height;
    private int width;
    private Color color;
    private Player player;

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

    public Player getPlayer() {
	return player;
    }

    public void setPlayer(final Player player) {
	this.player = player;
    }

    private boolean isBorderCollison(Entity body) {
	return body.getX() < 0 || body.getY() < 0 ||
	       body.getX() + body.getWidth() > width ||
	       body.getY() + body.getHeight() > height;
    }
}

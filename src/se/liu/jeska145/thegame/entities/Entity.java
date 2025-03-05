package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.Position;

import java.awt.*;

public abstract class Entity
{
    //All objects that are stored in room are of type entity
    protected Position position;
    protected int width;
    protected int height;
    protected Color color;

    public Entity(int x, int y, int width, int height, Color color) {
	this.position = new Position(x, y);
	this.width = width;
	this.height = height;
	this.color = color;
    }


    public int getX() {
	return position.getX();
    }
    public int getY() {
	return position.getY();
    }
    public int getWidth() {
	return width;
    }
    public int getHeight() {
	return height;
    }

    public Color getColor() {
	return color;
    }

    //Used for moving objects
    public void setPosition(int x, int y) {
	this.position = new Position(x, y);
    }

    public Position getPosition() {
	return position;
    }
}

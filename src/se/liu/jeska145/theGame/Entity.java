package se.liu.jeska145.theGame;

import java.awt.*;

public abstract class Entity
{
    //All objects that are stored in room are of type entity
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected Color color;

    public Entity(int x, int y, int width, int height, Color color) {
	this.x = x;
	this.y = y;
	this.width = width;
	this.height = height;
	this.color = color;
    }


    public int getX() {
	return x;
    }
    public int getY() {
	return y;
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
	this.x = x;
	this.y = y;
    }
}

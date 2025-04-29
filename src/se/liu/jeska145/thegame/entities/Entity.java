package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.Position;

import java.awt.*;

/**
 * Represents an abstract entity that exists in the room.
 * All objects that are stored in a room are of type Entity.
 *
 * @author jeska145
 */
public abstract class Entity
{
    protected Position position;
    protected int width;
    protected int height;
    protected Color color;

    /**
     * Constructs a new Entity at specified position, with size and color.
     *
     * @param x      the x-coordinate of the entity
     * @param y      the y-coordinate of the entity
     * @param width  the width of the entity
     * @param height the height of the entity
     * @param color  the color of the entity
     */
    protected Entity(int x, int y, int width, int height, Color color) {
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

    public void setPosition(int x, int y) {
	this.position.setX(x);
	this.position.setY(y);
    }



    public Position getPosition() {
	return position;
    }


}

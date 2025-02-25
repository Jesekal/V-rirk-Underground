package se.liu.jeska145;

public abstract class Entity
{
    //All objects that are stored in room are of type entity
    protected int x;
    protected int y;
    protected int width;
    protected int height;

    public Entity(int x, int y, int width, int height) {
	this.x = x;
	this.y = y;
	this.width = width;
	this.height = height;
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

    //Used for moving objects
    public void setPosition(int x, int y) {
	this.x = x;
	this.y = y;
    }
}

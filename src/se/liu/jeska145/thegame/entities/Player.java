package se.liu.jeska145.thegame.entities;

import se.liu.jeska145.thegame.util.AngleGetter;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.world.Room;

import java.awt.*;

public class Player extends Entity implements AngleGetter
{
    private int speed = 5;
    private int hp = 100;
    private Room room;

    public Player(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, width, height, color);
    }


    public int getSpeed() {
	return speed;
    }

    public int getHp() {
	return hp;
    }

    public void setHp(final int hp) {
	this.hp = hp;
    }

    public void setRoom(final Room room) {
	this.room = room;
    }

    public void shoot(final int targetX, final int targetY) {
	float targetAngle = getAngle(targetX, targetY);
	int xPos = getX() + getWidth() / 2 + (int) ( Math.cos(targetAngle) * getWidth());;
	int yPos = getY() + getHeight() / 2 + (int) ( Math.sin(targetAngle) * getHeight());
	this.room.createProjectileAtPosition(EntityType.ARROW, xPos, yPos, targetAngle);
    }

    public void changeHp(final int changeAmount) {
	hp += changeAmount;
    }
}

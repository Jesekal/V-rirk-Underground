package se.liu.jeska145;

import javax.swing.*;
import java.awt.*;

public class Player extends Entity
{
    private int speed = 5;
    private int hp = 100;
    public Player(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y);
	this.width = width;
	this.height = height;
	this.color = color;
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

    public void changeHp(final int changeAmount) {
	hp += changeAmount;
    }
}

package se.liu.jeska145;

import javax.swing.*;
import java.awt.*;

public class Player extends Entity
{
    private int speed = 10;
    private Color color;
    public Player(final int x, final int y, final int width, final int height, final Color color) {
	super(x, y, width, height);
	this.color = color;
    }

    public Color getColor() {
	return color;
    }

    public int getSpeed() {
	return speed;
    }
}

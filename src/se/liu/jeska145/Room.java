package se.liu.jeska145;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Room
{
    private int height;
    private int width;
    private Color color;
    private Player player = null;
    private List<RoomListener> listeners;
    private List<Enemy> enemies;

    public Room(final int width, final int height, final Color color) {
	this.height = height;
	this.width = width;
	this.color = color;
	this.listeners = new ArrayList<>();
	this.enemies = new ArrayList<>();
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

    public List<Enemy> getEnemies() {
	return enemies;
    }

    public void setPlayer(final Player player) {
	this.player = player;
    }

    public void tick() {
	updateEnemies();
	notifyListeners();
    }

    public void addEnemy(final Enemy enemy) {
	enemies.add(enemy);
    }

    private void updateEnemies() {
	for (Enemy enemy: enemies) {
	    enemy.update(player.getX(), player.getY());
	}
    }

    public void movePlayer(Direction direction) {
	if (direction == null) {
	    throw new IllegalArgumentException("Direction cannot be null");
	}
	int currentX = player.getX();
	int currentY = player.getY();
	switch (direction) {
	    case UP: player.setPosition(currentX, currentY - player.getSpeed());
	    break;
	    case DOWN: player.setPosition(currentX, currentY + player.getSpeed());
	    break;
	    case LEFT: player.setPosition(currentX - player.getSpeed(), currentY);
	    break;
	    case RIGHT: player.setPosition(currentX + player.getSpeed(), currentY);
	    break;
	    default:
		throw new IllegalArgumentException("Unexpected direction: " + direction);
	}
	if (isBorderCollison(player)) {
	    //Flytta tillbaka ifall gick utanför
	    player.setPosition(currentX, currentY);
	}
	notifyListeners();
    }

    public void addRoomListener(RoomListener rl) {
	listeners.add(rl);
    }

    private void notifyListeners() {
	for (RoomListener listener : listeners) {
	    listener.roomChanged();
	}
    }


    private boolean isBorderCollison(Entity body) {
	return body.getX() < 0 || body.getY() < 0 ||
	       body.getX() + body.getWidth() > width ||
	       body.getY() + body.getHeight() > height;
    }
}

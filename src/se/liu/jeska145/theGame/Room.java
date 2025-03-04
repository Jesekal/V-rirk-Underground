package se.liu.jeska145.theGame;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Room
{
    private int height;
    private int width;
    private Color color;
    private Player player = null;
    private List<RoomListener> listeners;
    private List<Enemy> enemies;
    private EntityMaker entityMaker;

    public Room(final int width, final int height, final Color color) {
	this.height = height;
	this.width = width;
	this.color = color;
	this.listeners = new ArrayList<>();
	this.enemies = new ArrayList<>();
	this.entityMaker = new EntityMaker();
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

    public void createEntityAtPosition(final EntityType type, final int x, final int y) {
	Entity entity = entityMaker.createEntityAtPosition(type, x, y);
	if (entity instanceof Enemy) {
	    addEnemy((Enemy) entity);
	}
    }

    private void addEnemy(final Enemy enemy) {
	enemies.add(enemy);
    }

    private void updateEnemies() {
	Iterator<Enemy> it = enemies.iterator();
	while (it.hasNext()) {
	    Enemy enemy = it.next();
	    enemy.update(player.getX(), player.getY());
	    if (entityCollision(enemy, player)) {
		player.changeHp(enemy.getDamage() * -1);
		System.out.println(player.getHp());
	    }
//	    if (enemy.isDead()) {
//		it.remove();
//	    }
	}

    }

    public void movePlayer(Direction direction) {
	if (direction == null) {
	    throw new IllegalArgumentException("Direction cannot be null");
	}
	int currentX = player.getX();
	int currentY = player.getY();
	switch (direction) {
	    case UP:
		player.setPosition(currentX, currentY - player.getSpeed());
		System.out.println("moving " + direction);
	    break;
	    case DOWN: player.setPosition(currentX, currentY + player.getSpeed());
		System.out.println("moving " + direction);
	    break;
	    case LEFT: player.setPosition(currentX - player.getSpeed(), currentY);
		System.out.println("moving " + direction);
	    break;
	    case RIGHT: player.setPosition(currentX + player.getSpeed(), currentY);
		System.out.println("moving " + direction);
	    break;
	    default:
		throw new IllegalArgumentException("Unexpected direction: " + direction);
	}
	if (isBorderCollison(player)) {
	    //Move back if went outside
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

    private boolean entityCollision(Entity entity1, Entity entity2) {
	int x1 = entity1.getX();
	int y1 = entity1.getY();
	int w1 = entity1.getWidth();
	int h1 = entity1.getHeight();

	int x2 = entity2.getX();
	int y2 = entity2.getY();
	int w2 = entity2.getWidth();
	int h2 = entity2.getHeight();

	boolean xOverlap = x1 < x2 + w2 && x1 + w1 > x2;
	boolean yOverlap = y1 < y2 + h2 && y1 + h1 > y2;

	return xOverlap && yOverlap;
    }

    private boolean isBorderCollison(Entity body) {
	return body.getX() < 0 || body.getY() < 0 ||
	       body.getX() + body.getWidth() > width ||
	       body.getY() + body.getHeight() > height;
    }
}

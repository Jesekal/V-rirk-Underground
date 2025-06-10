package se.liu.jeska145.thegame.world;

import se.liu.jeska145.thegame.entities.Enemy;
import se.liu.jeska145.thegame.entities.Entity;
import se.liu.jeska145.thegame.entities.HomingProjectileBoss;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.entities.Powerup;
import se.liu.jeska145.thegame.entities.Projectile;
import se.liu.jeska145.thegame.factory.EntityMaker;
import se.liu.jeska145.thegame.util.Direction;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.util.Position;
import se.liu.jeska145.thegame.util.ProjectileProperties;
import se.liu.jeska145.thegame.util.RoomExitListener;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * A room contains all entities that belong to that room.
 * The room handles all entities, including movement, actions and collisions.
 *
 * @author jeska145
 */
public class Room
{
    private int height;
    private int width;
    private Color color;
    private Player player = null;
    private List<Enemy> enemies;
    private List<Projectile> projectiles;
    private List<Powerup> powerups;
    private EntityMaker entityMaker;
    private boolean isActive = false;
    private RoomExitListener roomExitListener = null;
    private static final Random RANDOM = new Random();
    private static final float MAX_SPAWN_POSITION_MODIFIER = 0.75f;
    private static final float MIN_SPAWN_POSITION_MODIFIER = 0.25f;

    /**
     * Creates an instace of a room
     * @param width the width of the room in pixels (usually screenwidth)
     * @param height the height of the room in pixels (usually screenheight)
     * @param color the backgroundcolor of the room
     */
    public Room(final int width, final int height, final Color color) {
	this.height = height;
	this.width = width;
	this.color = color;
	this.enemies = new ArrayList<>();
	this.projectiles = new ArrayList<>();
	this.powerups = new ArrayList<>();
	this.entityMaker = new EntityMaker(this);		//certain entities needs a reference to the room they are in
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

    public List<Projectile> getProjectiles() {
	return projectiles;
    }

    public List<Powerup> getPowerups() {
	return powerups;
    }

    public List<HomingProjectileBoss> getBosses () {
	List<HomingProjectileBoss> bosses = new ArrayList<>();
	for (Enemy enemy : enemies) {
	    if (enemy instanceof HomingProjectileBoss) {  //Filters out only the bosses
		bosses.add((HomingProjectileBoss) enemy);
	    }
	}
	return bosses;
    }

    public ProjectileProperties getProjectileProperties() {
	return getPlayer().getArrowProperties();
    }

    public void setPlayer(final Player player) {
	this.player = player;
	this.isActive = true;
    }

    public void removePlayer() {
	this.player = null;
	this.isActive = false;
    }

    public void setRoomExitListener(RoomExitListener listener) {
	this.roomExitListener = listener;
    }

    @Override public String toString() {
	return "Room. Is active? " + isActive;
    }

    public void tick() {
	if (isActive) {		//This method should not be called at all if the room is not active, isActive is safety measure
	    updateEnemies();
	    updateProjectiles();
	    updatePowerups();
	    player.update();
	}
    }

    /**
     * Randomly generates content in the room
     *
     * @param difficultyLevel corresponds to the amount of enemies in the room
     */
    public void generateContent(final int difficultyLevel) {

	final List<EntityType> availableEnemies = List.of(EntityType.CHASING_ENEMY, EntityType.FIRING_ENEMY);

	if (RANDOM.nextBoolean()) {	//Spawn a random powerup in half of rooms
	    final List<EntityType> availablePowerups =
		    List.of(EntityType.ATTACKSPEED_POWERUP, EntityType.PIERCING_POWERUP, EntityType.HP_POWERUP, EntityType.BOUNCER_POWERUP);
	    int spawningAction = RANDOM.nextInt(availablePowerups.size());
	    EntityType powerUpToSpawn = availablePowerups.get(spawningAction);
	    createPowerupAtPosition(powerUpToSpawn, getWidth()/2, getHeight()/2);
	}

	for (int i = 0; i < difficultyLevel; i++) {
	    int spawningAction = RANDOM.nextInt(availableEnemies.size());
	    EntityType enemyToSpawn = availableEnemies.get(spawningAction);
	    int yPos = RANDOM.nextInt((int) (getHeight()*MIN_SPAWN_POSITION_MODIFIER), (int) (getHeight() * MAX_SPAWN_POSITION_MODIFIER));
	    int xPos = RANDOM.nextInt((int) (getWidth()*MIN_SPAWN_POSITION_MODIFIER), (int) (getWidth() * MAX_SPAWN_POSITION_MODIFIER));
	    createEnemyAtPosition(enemyToSpawn, xPos, yPos);
	}
    }

    public void generateBoss(final int difficultyLevel) {
	    int yPos = RANDOM.nextInt((int) (getHeight()*MIN_SPAWN_POSITION_MODIFIER), (int) (getHeight() * MAX_SPAWN_POSITION_MODIFIER));
	    int xPos = RANDOM.nextInt((int) (getWidth()*MIN_SPAWN_POSITION_MODIFIER), (int) (getWidth() * MAX_SPAWN_POSITION_MODIFIER));
	    createBossAtPosition(xPos, yPos, difficultyLevel);
    }

    public void createEnemyAtPosition(final EntityType type, final int x, final int y) {
	Enemy enemy = entityMaker.createEnemyAtPosition(type, x, y);
	addEnemy(enemy);
    }

    private void createBossAtPosition(final int x, final int y, final int dc) {
	HomingProjectileBoss boss = entityMaker.createBossAtPosition(x, y, dc);
	addEnemy(boss);
    }

    public void createProjectileAtPosition(final EntityType type, final int x, final int y, final float angle) {
	Projectile projectile = entityMaker.createProjectileAtPosition(type, x, y, angle);
	addProjectile(projectile);
    }

    public void createPowerupAtPosition(final EntityType type, final int x, final int y) {
	Powerup powerup = entityMaker.createPowerupAtPosition(type, x, y);
	addPowerup(powerup);
    }

    private void addEnemy(final Enemy enemy) {
	enemies.add(enemy);
    }

    private void addProjectile(final Projectile projectile) {
	projectiles.add(projectile);
    }

    private void addPowerup(final Powerup powerup) {
	powerups.add(powerup);
    }
    /**
     * Make the player shoot at closest target as long as a valid target exists
     */
    public void handlePlayerShootRequest() {
	Position closest = getClosestEnemy();
	if (closest != null) {
	    int targetX = closest.getX();
	    int targetY = closest.getY();
	    player.shoot(targetX, targetY);
	}
    }

    private void updateEnemies() {
	Iterator<Enemy> it = enemies.iterator();
	while (it.hasNext()) {
	    Enemy enemy = it.next();
	    enemy.update(player.getX(), player.getY());
	    if (isEntityCollision(enemy, player)) {
		player.changeHp(enemy.getDamage() * -1);
		System.out.println(player.getHp());
	    }
	    if (enemy.isDead()) {
		it.remove();
	    }
	}
    }

    private void updatePowerups() {
	Iterator<Powerup> it = powerups.iterator();
	while (it.hasNext()) {
	    Powerup powerup = it.next();
	    if (isEntityCollision(player, powerup)) {
		player.pickUpPowerup(powerup);
		powerup.setActive(false);
	    }
	    if (!powerup.isActive()) {
		it.remove();
	    }
	}
    }

    private void updateProjectiles() {
	Iterator<Projectile> it = projectiles.iterator();
	while (it.hasNext()) {
	    Projectile projectile = it.next();
	    projectile.update();
	    if (isBorderCollision(projectile)) {
		Direction wall = getCollisionDirection(projectile);
		projectile.handleBorderCollision(wall);
	    }
	    if (projectile.isFriendly()) {
		for (final Enemy enemy : enemies) {
		    if (isEntityCollision(projectile, enemy)) {
			projectile.handleEntityCollision();
			enemy.damage(projectile.getDamage());
		    }
		}
	    }
	    else if (isEntityCollision(projectile, player)) {
		projectile.handleEntityCollision();
		getPlayer().changeHp(projectile.getDamage() * -1);
	    }
	    if (!projectile.isActive()) {
		it.remove();
	    }
	}
    }

    /**
     * Used to move the player in wanted direction as long as it does not result in the player moving out of bounds
     * @param direction the direction the player should move in
     */
    public void movePlayer(Direction direction) {
	if (direction == null) {
	    throw new IllegalArgumentException("Direction cannot be null");
	}
	int currentX = player.getX();
	int currentY = player.getY();
	switch (direction) {
	    case UP:
		player.setPosition(currentX, currentY - player.getSpeed());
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
	if (isBorderCollision(player)) {
	    if (roomExitListener != null) {		//trying to exit room
		roomExitListener.onRoomExit(direction);
	    }

	    //Move back if went outside and not into another room
	    if (player != null) {
		player.setPosition(currentX, currentY);
	    }

	}

    }

    private Position getClosestEnemy() {
	//Returns the position of the enemy closest to the player
	Position closest = null;
	int minDistance = Integer.MAX_VALUE;
	for (final Enemy enemy : enemies) {
	    Position enemyPosition = enemy.getPosition();
	    int xDiff = enemyPosition.getX() - player.getX();
	    int yDiff = enemyPosition.getY() - player.getY();
	    int diagonal = (int) Math.sqrt(xDiff * xDiff + yDiff * yDiff);
	    if (diagonal < minDistance) {
		minDistance = diagonal;
		closest = enemyPosition;
	    }
	}
	return closest;
    }

    private Direction getCollisionDirection(Entity body) {
	if (body.getX() < 0) {
	    return Direction.LEFT;
	} else if (body.getX() + body.getWidth() > width) {
	    return Direction.RIGHT;
	} else if (body.getY() < 0) {
	    return Direction.UP;
	} else if (body.getY() + body.getHeight() > height) {
	    return Direction.DOWN;
	}
	return null; //If implemented correctly as of 12/3 -25, this should never happen
    }

    private boolean isEntityCollision(Entity entity1, Entity entity2) {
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

    private boolean isBorderCollision(Entity body) {
	return body.getX() < 0 || body.getY() < 0 ||
	       body.getX() + body.getWidth() > width ||
	       body.getY() + body.getHeight() > height;
    }
}

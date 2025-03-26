package se.liu.jeska145.thegame.world;

import se.liu.jeska145.thegame.entities.Enemy;
import se.liu.jeska145.thegame.entities.HomingProjectileBoss;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.ui.RoomViewer;
import se.liu.jeska145.thegame.util.Direction;
import se.liu.jeska145.thegame.util.RoomExitListener;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * A section contains a 3x3 grid of rooms
 * It handles the player moving between rooms as well as generating the rooms that exists within.
 *
 * @author jeska145
 */
public class Section implements RoomExitListener
{
    private Room[][] rooms;
    private int rows;
    private int cols;
    private int roomWidth;
    private int roomHeight;
    private Color backgroundColor;
    private int currentRow;
    private int currentCol;
    private Player player;
    private RoomViewer roomViewer;

    public Section(int rows, int cols, int roomWidth, int roomHeight, Color backgroundColor) {
	this.rows = rows;
	this.cols = cols;
	this.roomWidth = roomWidth;
	this.roomHeight = roomHeight;
	this.backgroundColor = backgroundColor;
	rooms = new Room[rows][cols];
	//generateRooms();
    }

    public void setRoomViewer(final RoomViewer roomViewer) {
	this.roomViewer = roomViewer;
    }

    public List<HomingProjectileBoss> getBosses() {
	List<HomingProjectileBoss> allBosses = new ArrayList<>();
	for (Room[] row : rooms) {
	    for (Room room : row) {
		allBosses.addAll(room.getBosses());
	    }
	}
	return allBosses;
    }

    public void generateRooms(int difficultyLevel) {
	for (int row = 0; row < rows; row++) {
	    for (int col = 0; col < cols; col++) {
		rooms[row][col] = new Room(roomWidth, roomHeight, backgroundColor);
		rooms[row][col].setRoomExitListener(this);
		if (row == rows - 1 && col == cols - 1) {	//Last iteration is boss room
		    rooms[row][col].generateBoss(difficultyLevel);
		    break;
		}
		rooms[row][col].generateContent(difficultyLevel);
	    }
	}
    }

    public Room getCurrentRoom() {
	return rooms[currentRow][currentCol];
    }

    public void setPlayer(Player player, int startRow, int startCol) {
	this.player = player;
	this.currentRow = startRow;
	this.currentCol = startCol;
	getCurrentRoom().setPlayer(player);
	player.setRoom(getCurrentRoom());
    }

    public void movePlayerToRoom(Direction direction) {
	int newRow = currentRow;
	int newCol = currentCol;
	int newPlayerX = player.getX();
	int newPlayerY = player.getY();

	switch (direction) {
	    case UP:
		newRow = currentRow - 1;
		newPlayerY = roomHeight - player.getHeight();
		break;
	    case DOWN:
		newRow = currentRow + 1;
		newPlayerY = 0;
		break;
	    case LEFT:
		newCol = currentCol - 1;
		newPlayerX = roomWidth - player.getWidth();
		break;
	    case RIGHT:
		newCol = currentCol + 1;
		newPlayerX = 0;
		break;
	}

	if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) { //If there is a room to move to
	    //Update currentroom and put player in new correct position
	    getCurrentRoom().removePlayer();
	    currentRow = newRow;
	    currentCol = newCol;
	    Room newRoom = getCurrentRoom();
	    newRoom.setPlayer(player);
	    player.setPosition(newPlayerX, newPlayerY);
	    player.setRoom(newRoom);
	    roomViewer.setRoom(newRoom);
	}
    }

    @Override public void onRoomExit(final Direction direction) {
	movePlayerToRoom(direction);
    }
}

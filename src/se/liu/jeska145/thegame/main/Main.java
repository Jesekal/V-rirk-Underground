package se.liu.jeska145.thegame.main;

import se.liu.jeska145.thegame.ui.RoomComponent;
import se.liu.jeska145.thegame.ui.RoomViewer;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.world.Room;
import se.liu.jeska145.thegame.world.Section;
import se.liu.jeska145.thegame.world.World;

import java.awt.*;

/**
 * Main handles setting up the game
 *
 * @author jeska145
 */
public class Main
{
    public static void main(String[] args) {
	Dimension screenSize = RoomComponent.getScreenSize();
	int roomWidth = screenSize.width;
	int roomHeight = screenSize.height;

//	Section currentSection = new Section(3,3,roomWidth, roomHeight, Color.BLACK);
//	currentSection.generateRooms(10);
//	currentSection.setPlayer(new Player(0, 0, 10, 10, Color.BLUE), 2, 2);
//	Room currentRoom = currentSection.getCurrentRoom();

	World world = new World(new Player(0, 0, 10, 10, Color.BLUE));
	RoomViewer viewer = new RoomViewer();
	world.setRoomViewer(viewer);
	world.generateNextSection();
	Section currentSection = world.getcurrentSection();
	Room currentRoom = currentSection.getCurrentRoom();


	world.setRoomViewer(viewer);
	viewer.show();
    }
}

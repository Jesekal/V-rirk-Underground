package se.liu.jeska145.thegame.main;

import se.liu.jeska145.thegame.ui.RoomComponent;
import se.liu.jeska145.thegame.ui.RoomViewer;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.world.Section;
import se.liu.jeska145.thegame.world.World;

import java.awt.*;

/**
 * Main handles setting up the game and all its components
 * It is this file that is runned when starting the game.
 *
 * @author jeska145
 */
public class Main
{
    public static void main(String[] args) {
	Dimension screenSize = RoomComponent.getScreenSize();
	World world = new World(new Player(0, 0, 10, 10, Color.BLUE));
	RoomViewer viewer = new RoomViewer();
	world.setRoomViewer(viewer);
	world.generateNextSection();
	Section currentSection = world.getCurrentSection();
	world.setRoomViewer(viewer);
	viewer.show();
    }
}

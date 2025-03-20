package se.liu.jeska145.thegame.world;

import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.ui.RoomComponent;

import java.awt.*;

/**
 * World contains all the sections and handles movement between them
 *
 * @author jeska145
 */
public class World
{
    private static final int SECTION_SIZE = 3;
    private Dimension screenSize = RoomComponent.getScreenSize();
    private int roomWidth = screenSize.width;
    private int roomHeight = screenSize.height;
    Section currentSection = null;
    private int currentSectionIndex = 0;
    private Player player = null;

    public World(final Player player) {
        this.player = player;
    }

    /**
     * Generates and moves the player to a new section.
     */
    public void generateNextSection() {
	currentSection = new Section(SECTION_SIZE, SECTION_SIZE, roomWidth, roomHeight, Color.BLACK);
        currentSection.generateRooms(getDifficulty());
        currentSectionIndex++;
        currentSection.setPlayer(player, 0, 0);
    }

    private int getDifficulty() {
        return (currentSectionIndex + 1) * 10;
    }

    public Player getPlayer() {
        return player;
    }

    public Section getcurrentSection() {
        return currentSection;
    }
}

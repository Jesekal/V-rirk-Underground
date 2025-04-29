package se.liu.jeska145.thegame.world;

import se.liu.jeska145.thegame.entities.HomingProjectileBoss;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.ui.RoomComponent;
import se.liu.jeska145.thegame.ui.RoomViewer;
import se.liu.jeska145.thegame.util.BossKillListener;
import se.liu.jeska145.thegame.util.GameOverListener;

import java.awt.*;

/**
 * World contains all the sections and handles movement between them
 *
 * @author jeska145
 */
public class World implements BossKillListener, GameOverListener
{
    private static final int SECTION_SIZE = 3;
    private Dimension screenSize = RoomComponent.getScreenSize();
    private int roomWidth = screenSize.width;
    private int roomHeight = screenSize.height;
    private Section currentSection = null;
    private int currentSectionIndex = 0;
    private Player player = null;
    private RoomViewer roomViewer = null;

    public World(final Player player) {
        this.player = player;
        player.addGameOverListener(this);
    }

    public void setRoomViewer(final RoomViewer roomViewer) {
        this.roomViewer = roomViewer;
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

    public void addGameOverListener(GameOverListener listener) {
        getPlayer().addGameOverListener(listener);
    }

    /**
     * Generates and moves the player to a new section.
     */
    public void generateNextSection() {
        currentSection = new Section(SECTION_SIZE, SECTION_SIZE, roomWidth, roomHeight, Color.BLACK);
        currentSection.generateRooms(getDifficulty());
        currentSection.setPlayer(player, 0, 0);
        player.setPosition(0,0);
        currentSection.setRoomViewer(roomViewer);
        System.out.println(currentSection.getCurrentRoom().toString());
        roomViewer.setRoom(currentSection.getCurrentRoom());
        for (HomingProjectileBoss boss : currentSection.getBosses()) {
            boss.setBossKillListener(this);
        }
    }

    @Override public void onBossKill() {
        currentSectionIndex++;
        generateNextSection();
        System.out.println("boss döddad");
    }

    @Override
    public void gameOver() {
        System.out.println("Game over! Restarting world...");

        currentSectionIndex = 0;
        generateNextSection();
        player.reset();
    }
}

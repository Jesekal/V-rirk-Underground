package se.liu.jeska145.thegame.main;

import se.liu.jeska145.thegame.ui.RoomComponent;
import se.liu.jeska145.thegame.ui.RoomViewer;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.util.EntityType;
import se.liu.jeska145.thegame.world.Room;

import java.awt.*;

public class Main
{
    public static void main(String[] args) {
	Dimension screenSize = RoomComponent.getScreenSize();
	int roomWidth = screenSize.width;
	int roomHeight = screenSize.height;
	Room room = new Room(roomWidth, roomHeight, Color.BLACK);
	room.setPlayer(new Player(room.getWidth() - 10, room.getHeight() - 10, 10, 10, Color.BLUE));
	room.getPlayer().setRoom(room);
	room.createEnemyAtPosition(EntityType.CHASING_ENEMY, room.getWidth() / 2, room.getHeight() / 2);
	//room.createEnemyAtPosition(EntityType.FIRING_ENEMY, room.getWidth() / 3, room.getHeight() / 2);
	for (int i = 0; i < 10; i++) {
	    room.createEnemyAtPosition(EntityType.FIRING_ENEMY, i * room.getWidth() / 10, room.getHeight() / 2);
	}
	room.createPowerupAtPosition(EntityType.ATTACKSPEED_POWERUP, room.getWidth() - 50, room.getHeight() / 2);
	room.createPowerupAtPosition(EntityType.PIERCING_POWERUP, 100, 100);
	for (int i = 0; i < 5; i++) {
	    room.createPowerupAtPosition(EntityType.BOUNCER_POWERUP, i * room.getWidth() / 5, room.getHeight() - 80);
	}
	room.createPowerupAtPosition(EntityType.HP_POWERUP, 100, 600);
	RoomViewer viewer = new RoomViewer(room);
	viewer.show();
    }
}

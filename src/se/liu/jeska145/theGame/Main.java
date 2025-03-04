package se.liu.jeska145.theGame;

import java.awt.*;

public class Main
{
    public static void main(String[] args) {
	Dimension screenSize = RoomComponent.getScreenSize();
	int roomWidth = screenSize.width;
	int roomHeight = screenSize.height;
	Room room = new Room(roomWidth, roomHeight, Color.BLACK);
	room.setPlayer(new Player(room.getWidth() - 10, room.getHeight() -10, 10, 10, Color.BLUE));
	room.addEnemy(new ChasingEnemy(100, 100, 10, 10, Color.YELLOW, 2));
	RoomViewer viewer = new RoomViewer(room);
	viewer.show();
    }
}

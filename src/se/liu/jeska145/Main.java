package se.liu.jeska145;

import java.awt.*;

public class Main
{
    public static void main(String[] args) {
	Room room = new Room(160, 90, Color.BLACK);
	room.setPlayer(new Player(50, 50, 10, 10, Color.BLUE));
	RoomViewer viewer = new RoomViewer(room);
	viewer.show();
    }
}

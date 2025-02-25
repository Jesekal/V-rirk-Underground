package se.liu.jeska145;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RoomViewer {
    private Room room;
    private JFrame frame = null;
    private RoomComponent roomComponent = null;
    private Timer timer = null;

    public RoomViewer(final Room room) {
	this.room = room;
	roomComponent = new RoomComponent(room);
	room.addRoomListener(roomComponent);
    }

    public void show() {
	frame = new JFrame("Dungeon Crawl - Room");
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setLayout(new BorderLayout());
	frame.setUndecorated(true);	//removes top bar
	frame.add(roomComponent, BorderLayout.CENTER);

	frame.pack();
	frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
	frame.setVisible(true);

	final Action doOneStep = new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		//room.movePlayer(Direction.UP);
	    }
	};

	timer = new Timer(500, doOneStep);
	timer.setCoalesce(true);
	timer.start();
    }
}
package se.liu.jeska145.thegame.ui;
import se.liu.jeska145.thegame.world.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * The purpose of this class is to interperet what is inside the current room and paint it, serving as an interface.
 * It also contains the loop of the game
 *
 * @author jeska145
 * @version 1.0
 */
public class RoomViewer {
    private Room room;
    private JFrame frame = null;
    private RoomComponent roomComponent = null;
    private Timer timer = null;

    /**
     * Creates an instance of roomviewer that will display a room with the help of a roomcomponent
     * @param room the room that will be shown
     */
    public RoomViewer(final Room room) {
	this.room = room;
	roomComponent = new RoomComponent(room);
    }

    public void setRoom(final Room room) {
	this.room = room;
	roomComponent.setRoom(room);
    }

    /**
     * Opens up a window that covers the screen and shows the game
     */
    public void show() {
	frame = new JFrame("THE GAME");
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
		room.tick();
		roomComponent.updateMovement();
		roomComponent.repaint();
	    }
	};

	timer = new Timer(50, doOneStep);
	timer.setCoalesce(true);
	timer.start();
    }
}
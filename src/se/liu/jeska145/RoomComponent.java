package se.liu.jeska145;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RoomComponent extends JComponent implements RoomListener{
    private Room room;

    public RoomComponent(Room room) {
	this.room = room;
	setupKeyBindings();
    }

    private void setupKeyBindings() {
	InputMap in = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	ActionMap act = getActionMap();

	in.put(KeyStroke.getKeyStroke("ESCAPE"), "exit");
	act.put("exit", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		System.exit(0);
	    }
	});
    }

    @Override
    public Dimension getPreferredSize() {
	return Toolkit.getDefaultToolkit().getScreenSize();		//screensize
    }

    public static Dimension getScreenSize() {
	return Toolkit.getDefaultToolkit().getScreenSize();
    }

    @Override
    protected void paintComponent(Graphics g) {
	//paint out deafult color of room and player
	Player player = room.getPlayer();
	super.paintComponent(g);
	g.setColor(this.room.getColor());
	g.fillRect(0, 0, getWidth(), getHeight());
	g.setColor(player.getColor());
	g.fillRect(player.getX(), player.getY(), player.getWidth(), player.getHeight());
    }

    @Override public void roomChanged() {
	repaint();
    }
}


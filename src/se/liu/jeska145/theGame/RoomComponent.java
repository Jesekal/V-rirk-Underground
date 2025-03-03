package se.liu.jeska145.theGame;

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
	in.put(KeyStroke.getKeyStroke("UP"), "moveUp");
	act.put("moveUp", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		room.movePlayer(Direction.UP);
	    }
	});
	in.put(KeyStroke.getKeyStroke("DOWN"), "moveDown");
	act.put("moveDown", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		room.movePlayer(Direction.DOWN);
	    }
	});
	in.put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
	act.put("moveLeft", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		room.movePlayer(Direction.LEFT);
	    }
	});
	in.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
	act.put("moveRight", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		room.movePlayer(Direction.RIGHT);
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
	//enemies
	for (Enemy e : room.getEnemies()) {
	    g.setColor(e.getColor());
	    g.fillRect(e.getX(), e.getY(), e.getWidth(), e.getHeight());
	}
    }

    @Override public void roomChanged() {
	repaint();
    }
}


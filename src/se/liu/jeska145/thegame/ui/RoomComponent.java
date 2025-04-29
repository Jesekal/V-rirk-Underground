package se.liu.jeska145.thegame.ui;

import se.liu.jeska145.thegame.entities.Enemy;
import se.liu.jeska145.thegame.entities.Player;
import se.liu.jeska145.thegame.entities.Powerup;
import se.liu.jeska145.thegame.entities.Projectile;
import se.liu.jeska145.thegame.util.Direction;
import se.liu.jeska145.thegame.world.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Roomcomponent is the part that is shown on the screen. It includes a room to show.
 * It also handles user input.
 *
 * @author jeska145
 * @version 1.0
 */
public class RoomComponent extends JComponent
{
    private Room room;
    //Variables to keep track which button is pressed down
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean enterPressed = false;

    /**
     * Creates an instance of roomcomponent that includes a room and listens for keypresses
     * @param room the room that is contained in roomcomponent
     */
    public RoomComponent(Room room) {
	this.room = room;
	setupKeyBindings();
    }

    public void setRoom(final Room room) {
	this.room = room;
    }

    private void setupKeyBindings() {
	InputMap in = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	ActionMap act = getActionMap();

	in.put(KeyStroke.getKeyStroke("pressed ENTER"), "enterPressed");
	act.put("enterPressed", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		enterPressed = true;
	    }
	});
	in.put(KeyStroke.getKeyStroke("released ENTER"), "enterReleased");
	act.put("enterReleased", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		enterPressed = false;
	    }
	});

	in.put(KeyStroke.getKeyStroke("pressed UP"), "upPressed");
	act.put("upPressed", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		upPressed = true;
	    }
	});
	in.put(KeyStroke.getKeyStroke("released UP"), "upReleased");
	act.put("upReleased", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		upPressed = false;
	    }
	});

	in.put(KeyStroke.getKeyStroke("pressed DOWN"), "downPressed");
	act.put("downPressed", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		downPressed = true;
	    }
	});
	in.put(KeyStroke.getKeyStroke("released DOWN"), "downReleased");
	act.put("downReleased", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		downPressed = false;
	    }
	});

	in.put(KeyStroke.getKeyStroke("pressed LEFT"), "leftPressed");
	act.put("leftPressed", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		leftPressed = true;
	    }
	});
	in.put(KeyStroke.getKeyStroke("released LEFT"), "leftReleased");
	act.put("leftReleased", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		leftPressed = false;
	    }
	});

	in.put(KeyStroke.getKeyStroke("pressed RIGHT"), "rightPressed");
	act.put("rightPressed", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		rightPressed = true;
	    }
	});
	in.put(KeyStroke.getKeyStroke("released RIGHT"), "rightReleased");
	act.put("rightReleased", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		rightPressed = false;
	    }
	});

	//Exit game with escape
	in.put(KeyStroke.getKeyStroke("ESCAPE"), "exit");
	act.put("exit", new AbstractAction() {
	    @Override
	    public void actionPerformed(ActionEvent e) {
		System.exit(0);
	    }
	});
    }

    /**
     * Gets called every tick to move the player and fire arrows depending on user input
     */
    public void updateMovement() {
	if (upPressed) {
	    room.movePlayer(Direction.UP);
	}
	if (downPressed) {
	    room.movePlayer(Direction.DOWN);
	}
	if (leftPressed) {
	    room.movePlayer(Direction.LEFT);
	}
	if (rightPressed) {
	    room.movePlayer(Direction.RIGHT);
	}
	if (enterPressed) {
	    room.handlePlayerShootRequest();
	}
    }

    @Override
    public Dimension getPreferredSize() {
	return Toolkit.getDefaultToolkit().getScreenSize();		//screensize
    }

    /**
     * Used when creating rooms to know what size to make them
     *
     * @return size of screen
     */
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

	//paint the player healthbar
	int barWidth = 30;
	int barHeight = 8;
	int barX = player.getX() - barWidth / 2 + player.getWidth() / 2;
	int barY = player.getY() - barHeight - 2;
	int currentHpWidth = (int) ((player.getHp() / (double) player.getMaxHp()) * barWidth);
	g.setColor(Color.RED);
	g.fillRect(barX, barY, barWidth, barHeight);
	g.setColor(Color.GREEN);
	g.fillRect(barX, barY, currentHpWidth, barHeight);
	//paint all entities
	for (Enemy e : room.getEnemies()) {
	    g.setColor(e.getColor());
	    g.fillRect(e.getX(), e.getY(), e.getWidth(), e.getHeight());
	}
	for (Projectile p : room.getProjectiles())
	{
	    g.setColor(p.getColor());
	    g.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());
	}
	for (Powerup p : room.getPowerups()) {
	    g.setColor(p.getColor());
	    g.fillRect(p.getX(), p.getY(), p.getWidth(), p.getHeight());
	}
    }

}


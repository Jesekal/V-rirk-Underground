package se.liu.jeska145.thegame.util;

/**
 * Used to notify listeners when the player tries to exit a room
 *
 * @author jeska145
 */
public interface RoomExitListener
{
    void onRoomExit(Direction direction);
}

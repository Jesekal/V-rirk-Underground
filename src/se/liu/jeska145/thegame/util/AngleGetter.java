package se.liu.jeska145.thegame.util;

/**
 * Function for entities that want to calucate the angle between themselves and another entity
 *
 * @author jeska145
 * @version 1.0
 */
public interface AngleGetter
{
    int getX();

    int getY();

    default float getAngle(int targetX, int targetY) {
	int xDiff = targetX - getX();
	int yDiff = targetY - getY();

	float angle = (float) Math.atan2(yDiff, xDiff);
	return angle;
    }
}

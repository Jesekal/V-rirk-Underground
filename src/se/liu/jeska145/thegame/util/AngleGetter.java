package se.liu.jeska145.thegame.util;

/**
 *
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

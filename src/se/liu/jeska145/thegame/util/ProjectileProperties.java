package se.liu.jeska145.thegame.util;

/**
 * Projectileproperties sparar information om projektiler som kan ändras
 *
 * @author jeska145
 */
public class ProjectileProperties
{
    private int pierce = 0;

    public ProjectileProperties(final int pierce) {
	this.pierce = pierce;
    }

    public int getPierce() {
	return pierce;
    }

    public void setPierce(final int pierce) {
	this.pierce = pierce;
    }
}

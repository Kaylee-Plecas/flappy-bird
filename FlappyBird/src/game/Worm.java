package game;
import java.awt.Color;
import java.awt.Graphics;
/**
 * Represents a worm reward that can be collected
 */
public class Worm extends Polygon implements Reward {
	public static int speed = 4;
	public int value = 20;
	/**
	 * creates a worm at the given position on the screen
	 *
	 * @param position
	 */
	public Worm(Point position) {
		super(new Point[] { new Point(0, 0), new Point(0, 10),new Point(10, 10),
				new Point(10, 20), new Point(14, 20), new Point(14, 5),
				new Point(5, 5), new Point(0, 5) }, position, 0);
	}
	/**
	 * when the bird collides with the worm 20 points are added to the users total
	 * points in the game
	 *
	 * @return the amount of points the user gets for having the bird collide
	 *  with a worm
	 */
	public int collect() {
		return 20;
	}
	/**
	 * uses the graphics brush to paint the worm pink.
	 *
	 * @param brush
	 */
	public void paint(Graphics brush) {
		brush.setColor(Color.pink);
		FlappyBird.makePolygon(this, brush);
	}
	/**
	 * gets the position on the screen the worm is currently at. 
	 * @return position of the worm on the screen
	 */
	public Point getPosition() {
		return position;
	}
	/**
	 * moves the worm to the left and rotates it slightly.
	 */
	public void move() {
		rotation += 1;
		position.x -= speed;
	}
	/**
	 * checks to see if the worm has moved off the screen
	 *
	 * @return true if the worm has moved off the screen and false if it is
	 *  still present on the screen
	 */
	public boolean offScreen() {
		if (position.x < -10) {
			return true;
		}
		return false;
	}
}

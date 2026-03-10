package game;
import java.awt.Color;
import java.awt.Graphics;
/**
 * Represents a Coin award that can be collected
 */
public class Coin extends Polygon implements Reward {
	public static int speed = 4;
	public int value = 10;
	/**
	 * makes a coin object at the given location
	 *
	 * @param position
	 */
	public Coin(Point position) {
		super(new Point[] { new Point(10, 0), new Point(20, 5),
				new Point(20, 15), new Point(10, 20), new Point(0, 15),
				new Point(0, 5) }, position, 0);
	}
	/**
	 * paints the coin orange using the graphics brush
	 *
	 * @param brush
	 */
	@Override
	public void paint(Graphics brush) {
		brush.setColor(Color.orange);
		FlappyBird.makePolygon(this, brush);
	}
	/**
	 * This represents when the bird collides with the coin 10 points 
	 * are awarded to the user.
	 *
	 * @return point value of the coin
	 */
	@Override
	public int collect() {
		return 10; // coin is worth 10
	}
	/**
	 * gets the position at which the coin is at on the screen
	 *
	 * @return position of the coin
	 */
	@Override
	public Point getPosition() {
		return position;
	}
	/**
	 * moves the coin to the left and slightly rotates it by one
	 */
	public void move() {
		rotation += 1;
		position.x -= speed;
	}
	/**
	 * checks to see if the coin has moved off the screen
	 *
	 * @return true if the coin has moved off the screen and false
	 *  if it is still present on the screen
	 */
	public boolean offScreen() {
		if (position.x < -10) {
			return true;
		}
		return false;
	}
}

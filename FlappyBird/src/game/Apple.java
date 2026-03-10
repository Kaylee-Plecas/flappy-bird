package game;
import java.awt.Color;
import java.awt.Graphics;
/**
* Represents an apple award in the flappy bird game. The apple moves left
* across the screen
*/
public class Apple extends Polygon implements Reward {
	public static int speed = 4;
	public int value = 15;
	/**
	 * makes an apple at the specified location. The apple is a square polygon.
	 *
	 * @param position
	 */
	public Apple(Point position) {
		super(new Point[] { new Point(0, 0), new Point(0, 10), 
				new Point(10, 10), new Point(10, 0) }, position, 0);
	}
	/**
	 * This represents when the bird collides with the apple 15 points are 
	 * awarded to the user.
	 *
	 * @return point value of apple
	 */
	public int collect() {
		return 15;
	}
	/**
	 * This makes the square polygon that is the apple red.
	 *
	 * @param brush
	 */
	public void paint(Graphics brush) {
		brush.setColor(Color.red);
		FlappyBird.makePolygon(this, brush);
	}
	/**
	 * returns the position the apple is in on the screen
	 *
	 * @return position of the apple
	 */
	public Point getPosition() {
		return position;
	}
	/**
	 * moves the apple to the left and slightly rotates it by 1.
	 */
	public void move() {
		rotation += 1;
		position.x -= speed;
	}
	/**
	 * checks if the apple has moved off the screen.
	 *
	 * @return true if the apple if off the screen, false otherwise.
	 */
	public boolean offScreen() {
		if (position.x < -10) {
			return true;
		}
		return false;
	}
}

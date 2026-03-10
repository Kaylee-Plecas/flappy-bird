package game;
import java.awt.Color;
import java.awt.Graphics;
/**
 * Represents a Bird object that the player can manipulate
 */
public class Bird extends Polygon{
	double gravity = 0.5;
	double velocity = 0;
	
	/**
	 * creates a bird polygon in the specified location
	 * @param position
	 */
	public Bird(Point position) {
		super(new Point[]{new Point(0, 0), new Point(25, 0),
				new Point(37.5, 12.5), new Point(25, 25), new Point(0, 25),
				new Point(-12.5, 12.5)},position, 0);
	}
	
	/**
	 * this paints the bird yellow using the graphics brush
	 * @param brush
	 */
	public void paint(Graphics brush) {
		brush.setColor(Color.yellow);
		FlappyBird.makePolygon(this, brush);
		brush.setColor(Color.white);
		brush.fillOval((int)this.position.x + 15,(int)this.position.y - 5,
				15, 15);
		brush.setColor(Color.black);
		brush.fillOval((int)this.position.x + 18,(int)this.position.y - 3,
				10, 10);
	}
	
	/**
	 * checks to see if the bird has collided with any items. Whether that be
	 * the pipes, coins, worms, or the apples.
	 * @param other
	 * @return true if the bird has collided with another polygon shape.
	 *  returns false otherwise.
	 */
	public boolean collides(Polygon other) {
		for(Point point: other.getPoints()) {
			if(this.contains(point)) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * gives velocity which the bird moves
	 */
	public void flap() {
		velocity = -6;
	}
	
	/**
	 * updates position of the bird by applying gravity to its velocity. 
	 * This makes a falling movement.
	 * @param brush
	 */
	public void move(Graphics brush) {
		Runnable birdFall = () -> {
		velocity += gravity;
		position.y += velocity;
		};
		
		birdFall.run();
	}
}

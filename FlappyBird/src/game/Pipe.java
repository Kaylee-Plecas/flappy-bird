package game;

import java.awt.Color;
import java.awt.Graphics;
/**
 * Represents a pipe that the bird must avoid.
 */

public class Pipe extends Polygon {
	public static int speed = 4;
	
	
	/**
	 * Uses the inputed values to create a polygon with a rectangular shape
	 * @param position
	 * @param width
	 * @param height
	 */
	public Pipe(Point position, int width, int height) {
		super(new Point[] {new Point(0,0), new Point(width, 0), 
				new Point(width, height), new Point(0,height)}, position, 0);
	}
	
	
	
	/**
	 * Moves the shape to the left at the specified instance variable, speed
	 */
	public void move() {
		position.x -= speed;
	}
	
	
	/**
	 * Sets color to dark gray and paints the pipe on the screen
	 * @param brush
	 */
	public void paint(Graphics brush) {
		brush.setColor(Color.darkGray);
		makePolygon(this, brush);
	}
	
	/**
	 * @return boolean for if pipe is off screen
	 */
	public boolean offScreen() {
		if(position.x < -10) {
			return true;
		}
		return false;
	}
	
	/**
	 * checks if the pipe collides with other polygon
	 * @param other
	 * @return boolean for if pipe collides with another polygon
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
	 * Helper method to draw the polygon
	 * @param poly
	 * @param brush
	 */
	public static void makePolygon(Polygon poly, Graphics brush) {
		Point[] points = poly.getPoints();
		
		int[] xs = new int[points.length];
		int[] ys = new int[points.length];
		
		for(int i = 0; i < points.length; i++) {
			xs[i] = (int)points[i].getX();
			ys[i] = (int)points[i].getY();
		}
		
		brush.fillPolygon(xs, ys, points.length);
	}
}

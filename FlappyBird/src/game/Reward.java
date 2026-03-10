package game;

import java.awt.Color;
import java.awt.Graphics;
/**
 * Interface for rewards
 */
public interface Reward{
	
	/**
	 * draws shape on screen
	 * @param brush
	 */
	public void paint(Graphics brush);
	
	/**
	 * @return point value of reward
	 */
	public int collect();
	
	/**
	 * returns position of reward
	 * @return position Point
	 */
	public Point getPosition();
	
	/**
	 * moves the rewards on the screen
	 */
	public void move();
	
	/**
	 * Used to determine if a reward is no longer on the screen
	 * @return if reward is off screen
	 */
	public boolean offScreen();
	
}

package game;

/*
CLASS: YourGameNameoids
DESCRIPTION: Extending Game, YourGameName is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
      it is your control center.

*/
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

class FlappyBird extends Game implements KeyListener {
	public Bird flappyBird;
	public ArrayList<Pipe> pipes;
	public ArrayList<Reward> rewards;
	static int points = -1;
	Random random = new Random();
	public static boolean gameOver = false;
	public int counter = 0;
	public int rewardCount = 0;

	
	/**
	 * constructor for FlappyBird game
	 * creates instance of bird since there is only ever one bird per game
	 * spawns initial pipes and rewards to start game
	 */
	public FlappyBird() {
		super("FlappyBird!", 800, 600);
		this.setFocusable(true);
		this.requestFocus();
		this.addKeyListener(this);

		flappyBird = new Bird(new Point(100, 300));

		rewards = new ArrayList<>();
		pipes = new ArrayList<>();
		spawnRewards();
		spawnPipe();
	}
	
	
	//inner class to organize scorekeeping and game over logic
	 public class Scoreboard {
		 
		 /**
		  * displays score in the upper left corner
		  * @param brush
		  * @see point total in corner
		  */
		public static void displayScore(Graphics brush) {
			brush.setColor(Color.white);
			brush.drawString("Points: " + points, 10, 10);
		}
		
		/**
		 * calls for game over display to be shown
		 * @param brush
		 */
		public static void gameOver(Graphics brush) {
			gameOver = true;
			GameOverDisplay display = new GameOverDisplay();
			display.paint(brush);
			
		}
	}
	 
	 //inner class to contain the display used when game is over
	static class GameOverDisplay{
		/**
		 * Sets background to black with red game over text
		 * @param brush
		 */
		public void paint(Graphics brush) {
			brush.setColor(Color.black);
			brush.fillRect(0, 0, 800, 600);
			brush.setColor(Color.red);
			brush.drawString("Game Over!", 350, 300);
			brush.drawString("Points : " + points, 350, 350);
		}
	}
	
	

	/**
	 * Randomizes upper and lower pipe with a gap big enough that flappy bird 
	 * can fit through. Every 5 pipes that are passed and move off the screen 
	 * causes the speed to increase, increasing the difficulty of the game. Also
	 * spawns the rewards since there is a set of rewards for each pipe.
	 * @see upper and lower pipe with randomized gap
	 */
	private void spawnPipe() {
		pipes.clear();
		spawnRewards();

		int gap = 175;//Ensure this is large enough for the bird to pass through
	    int pipeWidth = 50;
	    int minPipeHeight = 50;
	    int maxPipeHeight = 400;
	  
	    Random random = new Random();
	    //randomly decide if the top pipe should be longer or shorter
	    boolean topPipeLonger = random.nextBoolean();
	    int upperPipeHeight, lowerPipeHeight;
	    if (topPipeLonger) {
	        //make the top pipe taller and bottom pipe shorter
	        upperPipeHeight = random.nextInt((maxPipeHeight - minPipeHeight) + 
	        		1) + minPipeHeight;
	        lowerPipeHeight = 675 - upperPipeHeight - gap;
	    } else {
	        //make the bottom pipe taller and top pipe shorter
	        lowerPipeHeight = random.nextInt((maxPipeHeight - minPipeHeight) +
	        		1) + minPipeHeight;
	        upperPipeHeight = 675 - lowerPipeHeight - gap;
	    }
	    
	    // Upper pipe 
	    pipes.add(new Pipe(new Point(800, 0), pipeWidth, 
	    		upperPipeHeight));
	    // Lower pipe 
	    pipes.add(new Pipe(new Point(800, 675 - 
	    		lowerPipeHeight), pipeWidth, lowerPipeHeight));
	   
	    counter++;
	    points++;
	    if(counter % 5 == 0) {
	    	Pipe.speed += 2;
	    	Apple.speed += 2;
	    	Worm.speed += 2;
	    	Coin.speed += 2;
	    }

	}
	
	
	/**
	 * Spawns one of each reward in a randomized location. Every five sets of 
	 * rewards that are spawned, there will be a golden apple that is a 
	 * different color than the original apple and also has a higher point value
	 */
	private void spawnRewards() {
		rewards.clear();
		int rewardAreaStart = 200;
		int rewardAreaEnd = 750;
		
		
		//anonymous inner class to create golden apple variant of apple
		Apple goldenApple = new Apple(new Point((random.nextInt(rewardAreaEnd -
				rewardAreaStart) + rewardAreaStart), 
				(random.nextInt(500) + 50))){
			@Override
			public void paint(Graphics brush) {
				brush.setColor(Color.yellow);
				FlappyBird.makePolygon(this, brush);
			}
			
			@Override
			public int collect() {
				return 50;
			}
		};
		
		//adds goldenApple every five times the rewards are spawned
		if(rewardCount % 5 == 0) {
			rewards.add(goldenApple);
		}
		
		rewards.add(new Coin(new Point((random.nextInt(rewardAreaEnd -
				rewardAreaStart) + rewardAreaStart), 
				(random.nextInt(500) + 50))));
		rewards.add(new Worm(new Point((random.nextInt(rewardAreaEnd - 
				rewardAreaStart) + rewardAreaStart), 
				(random.nextInt(500) + 50))));
		rewards.add(new Apple(new Point((random.nextInt(rewardAreaEnd - 
				rewardAreaStart) + rewardAreaStart), 
				(random.nextInt(500) + 50))));
		rewardCount++;
	}
	
	
	/**
	 * Displays all of the elements necessary for the game
	 * @param brush
	 * @see moving of elements
	 */
	public void paint(Graphics brush) {
		if (!gameOver) {
			//drawing the background 
			brush.setColor(Color.cyan);
			brush.fillRect(0, 0, width, 400);
			brush.setColor(Color.green);
			brush.fillRect(0, 400, width, 200);
			
			//move flappy bird down with gravity
			flappyBird.move(brush);
			flappyBird.paint(brush);
			
			//for each reward paint on the screen and move using 
			//the move method
			for(Reward reward : rewards) {
				reward.paint(brush);
				reward.move();
				
				//if flappy bird collides with the reward, add the designated 
				//amount of points and remove from the array
				if (flappyBird.collides((Polygon) reward)) {
					points += reward.collect();
					rewards.remove(reward);
					break;
				}
				//if the reward moves off screen, remove from array
				if (reward.offScreen()) {
					rewards.remove(reward);
					break;
				}
			}

			Iterator<Pipe> pipeIterator = pipes.iterator();
			//paint and move pipes 
			while (pipeIterator.hasNext()) {
				Pipe pipe = pipeIterator.next();
				pipe.paint(brush);
				pipe.move();
				
				//if the pipe collides with flappy bird, or if flappy 
				//bird falls off the screen call gameOver method
				if (pipe.collides((Polygon) flappyBird) ||
						flappyBird.position.y > 600) {
					Scoreboard.gameOver(brush);
					break;
				}
				
				//if pipes moves off screen remove from array and spawn in a new
				//pipe
				if (pipe.offScreen()) {
					pipes.remove(pipe);
					spawnPipe();
					break;
				}
			}
			
			//update score in each paint
			Scoreboard.displayScore(brush);

			if (!gameOver) {
				repaint();
			}
		}
	}
	
	
	/**
	 * @param e
	 * @see flappy bird flap when key pressed or restart game
	 */
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_SPACE) {
			if (!gameOver) {
				flappyBird.flap();
			} else {
				//if the game is over, space bar resets game
				this.resetGame();
			}
		}
	}

	/**
	 * helper method for drawing polygons
	 * @param poly
	 * @param brush
	 */
	public static void makePolygon(Polygon poly, Graphics brush) {
		Point[] points = poly.getPoints();

		int[] xs = new int[points.length];
		int[] ys = new int[points.length];

		for (int i = 0; i < points.length; i++) {
			xs[i] = (int) points[i].getX();
			ys[i] = (int) points[i].getY();
		}

		brush.fillPolygon(xs, ys, points.length);
	}

	public static void main(String[] args) {
		FlappyBird a = new FlappyBird();
		a.repaint();
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub

	}
	
	/**
	 * resets stats, points, and spawns in new elements
	 */
	public void resetGame() {
		gameOver = false;
		points = -1;
		Pipe.speed = 4;
		Apple.speed = 4;
		Worm.speed = 4;
		Coin.speed = 4;
		this.flappyBird = new Bird(new Point(100, 300));
		this.pipes.clear();
		this.rewards.clear();
		spawnRewards();
		spawnPipe();
		repaint();
	}
}
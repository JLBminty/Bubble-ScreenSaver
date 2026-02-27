/*
 * Bubble manager, creates and moves bubbles. 
 * Bubbles bounce on the border of the box, and are repositioned randomly when bumping into another bubble
 */

package bubbles;

import java.util.ArrayList;
import java.util.Random;

public class BubbleManager implements Runnable {
	private final ArrayList<Bubble> bubbles = new ArrayList<>();

	private final int width;
	private final int height;
	private final Random randomNumberGenerator = new Random();
	private final long deltaMilliseconds;

	public BubbleManager(int width, int height, long deltaMilliseconds) {
		this.width = width;
		this.height = height;
		this.deltaMilliseconds = deltaMilliseconds;
	}

	public ArrayList<Bubble> getBubbles() {
		return bubbles;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public void add() {
		add(1 + randomNumberGenerator.nextInt(10)); // between 1 and 10)
	}

	// places a bubble in an open space
	private void place(Bubble bubble) {
		int radius = bubble.getRadius();
		while (true) {
			bubble.setX(radius + (width - 2 * radius) * randomNumberGenerator.nextFloat());
			bubble.setY(radius + (height - 2 * radius) * randomNumberGenerator.nextFloat());
			boolean clean = true;
			//determine who pops in bubble-bubble collision
			for (Bubble otherBubble : bubbles) {
				if (otherBubble != bubble && bubble.getDistance(otherBubble) <= 0) {
					clean = false;
					break;
				}
			}
			if (clean) {
				break;
			}
		}
	}

	// adds bubbles.
	public void add(int adding) {
		int added = 0;
		synchronized (bubbles) {
			while (added < adding) {
				int radius = 5 + randomNumberGenerator.nextInt(20); // between 5 and 24
				Bubble bubble = new Bubble(radius, 0, 0);
				bubbles.add(bubble);
				bubble.setSpeedX((2 * randomNumberGenerator.nextFloat() - 1) * 50);
				bubble.setSpeedY((2 * randomNumberGenerator.nextFloat() - 1) * 50);
				added += 1;
				place(bubble); // moves the bubble randomly 
			}
		}
	}

	// does the check for bounding and for bumping into other bubbles
	private void move() {
		synchronized (bubbles) {
			for (Bubble bubble : bubbles) {
				bubble.updateColorAndSpokeAngle();
				float newX = bubble.getX() + deltaMilliseconds * bubble.getSpeedX() / 1000;
				float newY = bubble.getY() + deltaMilliseconds * bubble.getSpeedY() / 1000;
				float radius = bubble.getRadius();
				bubble.setX(newX);
				bubble.setY(newY);
				//handles collisions
				for (Bubble otherBubble : bubbles) {
					if (otherBubble == bubble) {
						continue;
					}
					float distance = bubble.getDistance(otherBubble);
					if (distance < 0) {
						place(bubble);
						break;
					}
				}
				if (newX - radius <= 0 || (newX + radius >= width)) {
					bubble.setSpeedX(-bubble.getSpeedX());
				}
				if (newY - radius <= 0 || (newY + radius >= height)) {
					bubble.setSpeedY(-bubble.getSpeedY());
				}
			}
		}
	}
	
	@Override
	public void run() {
		while (true) {
			try {
				move();
				Thread.sleep(deltaMilliseconds);
			} catch (InterruptedException ignored) {
			}
		}
	}
	
}

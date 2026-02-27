/*
 * 2D drawing of a collection of circles
 */

package bubbles;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;

import javax.swing.JPanel;

@SuppressWarnings("serial")
public class BubbleDisplay extends JPanel {

	private final List<Bubble> bubbles;
	private final int bubbleAreaWidth;
	private final int bubbleAreaHeight;

	public BubbleDisplay(BubbleManager bubbleManager) {
		super();
		bubbles = bubbleManager.getBubbles();
		bubbleAreaWidth = bubbleManager.getWidth(); //area containing the buubles
		bubbleAreaHeight = bubbleManager.getHeight(); //area containing the bubble manager
		setMinimumSize(new Dimension(bubbleAreaWidth, bubbleAreaHeight));
	}

	@Override
	//bubble area drawing
	protected void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		float widthOffset = (getWidth() - bubbleAreaWidth) / 2f;
		float heightOffset = (getHeight() - bubbleAreaHeight) / 2f;
		graphics.setColor(Color.lightGray);
		graphics.fillRect((int) widthOffset, (int) heightOffset, bubbleAreaWidth, bubbleAreaHeight);
		synchronized (bubbles) {
			bubbles.forEach((bubble) -> {
				draw(bubble, graphics, widthOffset, heightOffset);
			});
		}
	}

	//draw bubbles within bubble area
	private void draw(Bubble bubble, Graphics graphics, float widthOffset, float heightOffset) {
		int diameter = bubble.getDiameter();
		int radius = bubble.getRadius();
		graphics.setColor(bubble.getColor());
		graphics.drawOval((int) (widthOffset + bubble.getLeftX()), (int) (heightOffset + bubble.getTopY()), diameter,
				diameter);
		graphics.fillOval((int) (widthOffset + bubble.getLeftX() + radius / 2),
				(int) (heightOffset + bubble.getTopY() + radius / 2), radius, radius);
		float spokeAngle = bubble.getSpokeAngle();
		double deltaX = radius * Math.cos(spokeAngle);
		double deltaY = radius * Math.sin(spokeAngle);
		graphics.drawLine((int) (widthOffset + bubble.getX() - deltaX), (int) (heightOffset + bubble.getY() - deltaY),
				(int) (widthOffset + bubble.getX() + deltaX), (int) (heightOffset + bubble.getY() + deltaY));
		graphics.drawLine((int) (widthOffset + bubble.getX() + deltaY), (int) (heightOffset + bubble.getY() - deltaX),
				(int) (widthOffset + bubble.getX() - deltaY), (int) (heightOffset + bubble.getY() + deltaX));
	}
}

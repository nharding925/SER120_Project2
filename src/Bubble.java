import wheels.users.*;
import java.awt.Color;

public class Bubble {

	// Creating variables
	private Ellipse outline, bubble, shine;
	private int x, y;
	private int outlineWidth, bubbleWidth, shineWidth;

	// Bubble constructor
	public Bubble() {
		this(0, 0);
	}

	// Constructor where you choose location
	public Bubble(int x, int y) {
		this(x, y, new Color(0, 151, 167), new Color(77, 208, 225), new Color(224, 247, 250));

	}

	// Constructor where you choose location and color
	public Bubble(int x, int y, Color outlineC, Color bubbleC, Color shineC) {
		this(x, y, outlineC, bubbleC, shineC, 100, 95, 20);

	}

	public Bubble(int x, int y, Color outlineC, Color bubbleC, Color shineC, int outlineWidth, int bubbleWidth,
			int shineWidth) {
		outline = new Ellipse();
		outline.setColor(outlineC);
		outline.setSize(outlineWidth, outlineWidth);

		bubble = new Ellipse();
		bubble.setColor(bubbleC);
		bubble.setSize(bubbleWidth, bubbleWidth);

		shine = new Ellipse();
		shine.setColor(shineC);
		shine.setSize(shineWidth, shineWidth);

		setLocation(x, y, outlineWidth, bubbleWidth, shineWidth);

	}

	// Getters and setters
	public void setLocation(int x, int y, int outlineWidth, int bubbleWidth, int shineWidth) {
		this.x = x;
		this.y = y;
		this.outlineWidth = outlineWidth;
		this.bubbleWidth = bubbleWidth;
		this.shineWidth = shineWidth;

		//Equation to make shine proportional to bubble
		outline.setLocation(x, y);
		bubble.setLocation(x + (outlineWidth - bubbleWidth) / 2, y + (outlineWidth - bubbleWidth) / 2);
		shine.setLocation(x + (bubbleWidth - (2 * outlineWidth)) / 2 + bubbleWidth - shineWidth, 
                y + ((2 * outlineWidth) - bubbleWidth) / shineWidth);
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setOutlineColor(Color color) {
		outline.setColor(color);
	}

	public void setBubbleColor(Color color) {
		bubble.setColor(color);
	}

	public void setShineColor(Color color) {
		shine.setColor(color);
	}

}

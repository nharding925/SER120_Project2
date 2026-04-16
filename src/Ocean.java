import wheels.users.*;
import java.awt.Color;

public class Ocean {

	//Creating variables
	private Rectangle r1, r2, r3, r4;
	private int x, y;

	//Constructor for Ocean
	public Ocean() {
		this(0, 0);
	}

	//Constructor for Ocean where you can change location
	public Ocean(int x, int y) {
		this(x, y, new Color(178, 235, 242), new Color(128, 222, 234), new Color(77, 208, 225),
				new Color(38, 198, 218));
	}

	//Constructor for Ocean where you can change location and color
	public Ocean(int x, int y, Color color1, Color color2, Color color3, Color color4) {
		r1 = new Rectangle();
		r1.setColor(color1);
		r1.setSize(720, 125);

		r2 = new Rectangle();
		r2.setColor(color2);
		r2.setSize(720, 125);

		r3 = new Rectangle();
		r3.setColor(color3);
		r3.setSize(720, 125);

		r4 = new Rectangle();
		r4.setColor(color4);
		r4.setSize(720, 125);

		setLocation(x, y);
	}

	//Function to set location for all objects
	public void setLocation(int x, int y) {
		this.x = x;
		this.y = y;
		r1.setLocation(x, y);
		r2.setLocation(x, y + 125);
		r3.setLocation(x, y + 250);
		r4.setLocation(x, y + 375);
	}
 
	//Getters and setters
	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setR1Color(Color color) {
		r1.setColor(color);
	}

	public void setR2Color(Color color) {
		r2.setColor(color);
	}

	public void setR3Color(Color color) {
		r3.setColor(color);
	}

	public void setR4Color(Color color) {
		r4.setColor(color);
	}

}

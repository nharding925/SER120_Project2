import wheels.users.*;
import java.awt.Color;

public class Fish {

	// Creating variables
	private DraggableEllipse body;
	private Ellipse eye;
	private Rectangle tail;
	private int x, y;

	// Constructor where you choose location
	public Fish(int x, int y) {
		this(x, y, new Color(248, 187, 208), new Color(0, 0, 0), new Color(248, 187, 208));

	}

	// Constructor where you choose location and color
	public Fish(int x, int y, Color bodyC, Color eyeC, Color tailC) {
		
		tail = new Rectangle();
		tail.setColor(tailC);
		tail.setSize(20, 60);
		
		body = new DraggableEllipse(this);
		body.setColor(bodyC);
		body.setSize(100, 40);

		eye = new Ellipse();
		eye.setColor(eyeC);
		eye.setSize(6, 6);
		

		setLocation(x, y);

	}

	// Getters and setters
	public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
        body.setLocation(x, y + 10);
        eye.setLocation(x + 80, y + 25);
        tail.setLocation(x, y);
    }

	public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
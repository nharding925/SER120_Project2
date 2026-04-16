import wheels.users.*;
import java.awt.Color;
import java.awt.event.MouseEvent;

public class Clam implements Click {

	// Creating variables
	private Ellipse bottomShell, topShell2; 
	private ClickableShell topShell;
	private Bubble pearl;
	private int x, y;

	// Constructor where you choose location
	public Clam(int x, int y) {
		this(x, y, new Color(255, 245, 157), new Color(251, 192, 45), new Color(224, 247, 250));

	}

	// Constructor where you choose location and color
	public Clam(int x, int y, Color topC, Color bottomC, Color pearlC) {
		topShell = new ClickableShell(this);
		topShell.setColor(topC);
		topShell.setSize(80, 50);

		bottomShell = new Ellipse();
		bottomShell.setColor(bottomC);
		bottomShell.setSize(100, 60);

		pearl = new Bubble(x, y, new Color(81, 45, 168), new Color(209, 196, 233), new Color(255, 255, 255), 20, 19,
				5);
		
		topShell2 = new Ellipse();
		topShell2.setColor(topC);
		topShell2.setSize(80, 50);
		topShell2.hide();

		setLocation(x, y);
		
	}

	// Getters and setters
	public void setLocation(int x, int y) {
		this.x = x;
		this.y = y;

		topShell.setLocation(x + 10, y);
		topShell2.setLocation(x + 10, y + 30);
		bottomShell.setLocation(x, y + 40);
		pearl.setLocation(x + 40, y + 30, 20, 19, 5);
	}

	public void handleClick(MouseEvent e) {
        topShell.hide();
        topShell2.show();
    }
}

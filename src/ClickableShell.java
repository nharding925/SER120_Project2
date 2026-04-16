import java.awt.event.MouseEvent;
import wheels.users.Ellipse;

public class ClickableShell extends Ellipse {
    private Click target;

    public ClickableShell(Click target) {
        this.target = target;
    }

	//Moves shell to a new location
	@Override
	public void mousePressed(MouseEvent e) {
		target.handleClick(e);
		
	}
}
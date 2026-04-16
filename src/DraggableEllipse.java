
import wheels.users.Ellipse;
import java.awt.event.MouseEvent;

public class DraggableEllipse extends Ellipse {
    private int prevX, prevY;
    private Fish fish; 

    public DraggableEllipse() {
        super();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        prevX = e.getX();
        prevY = e.getY();
    }

    public DraggableEllipse(Fish fish) {
        super();
        this.fish = fish;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        int dx = e.getX() - prevX;
        int dy = e.getY() - prevY;
        
        if (fish != null) {
            fish.setLocation(fish.getX() + dx, fish.getY() + dy);
        } else {
            setLocation(getXLocation() + dx, getYLocation() + dy);
        }
        
        prevX = e.getX();
        prevY = e.getY();
    }
}
//Author:Nathaniel Harding
import java.awt.Color;

import wheels.users.*;

public class Main extends Frame {
	
	private Ocean ocean;
	private Bubble bubble, bubble2, bubble3;
	private Clam clam;
	private Fish fish ,fish2;
	
	public Main() {
		ocean = new Ocean();
		bubble = new Bubble(80, 80);
		bubble2 = new Bubble(200, 200);
		bubble3 = new Bubble(500, 150);
		clam = new Clam(200, 400);
		Fish fish = new Fish(400, 300);
		Fish fish2 = new Fish(350, 200,  new Color(100, 255, 218), new Color(0, 0, 0), new Color(100, 255, 218));
	}

	public static void main(String[] args) {
		new Main();

	}
	
	

}

package rendering;

import javax.swing.*;

public class Renderer {

    private final JFrame frame;
    private World world;

    public Renderer(){
        this.frame = new JFrame("Rotating objects");
    }

    public void setWindowSize(int width, int height){
        this.frame.setSize(width, height);
    }

    public void setWorld(World world){
        this.world = world;
    }

    public void setup(){
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(this.world);
    }
}

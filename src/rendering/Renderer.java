package rendering;

import graphics.threeD.Object3D;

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

    public void setRenderObject3D(Object3D object){
        if(this.world == null) {
            this.world = new World();
        }
        this.world.setObject(object);
    }

    public void init(){
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(this.world);
    }

    public void render(){
        world.repaint();
    }
}

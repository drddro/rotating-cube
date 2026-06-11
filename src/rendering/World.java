package rendering;

import graphics.Object3D;

import javax.swing.*;
import java.awt.*;

public class World extends JPanel {

    private final Camera camera;

    private Object3D object;
    private Timer animationTimer;

    public World(){
        this.camera = new Camera();
    }

    public void setObject(Object3D object){
        this.object = object;
    }

    public void startAnimation(TransformationAnimation animation, int fps) {
        if (animationTimer != null) animationTimer.stop();
        animationTimer = new Timer(1000 / fps, e -> {
            animation.applyTransformation(object);
            repaint();
        });
        animationTimer.start();
    }

    public void stopAnimation() {
        if (animationTimer != null) animationTimer.stop();
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
    }
}

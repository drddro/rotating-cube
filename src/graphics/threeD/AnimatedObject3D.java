package graphics.threeD;

import graphics.Face;
import rendering.animations.TransformationAnimation;

import javax.swing.*;
import java.util.List;

public class AnimatedObject3D extends Object3D{

    private TransformationAnimation animation;
    private Timer animationTimer;

    public AnimatedObject3D(List<Face> faces) {
        super(faces);
    }

    public static AnimatedObject3D from(Object3D obj) {
        return new AnimatedObject3D(obj.getFaces());
    }

    public void setAnimation(TransformationAnimation animation){
        this.animation = animation;
    }

    public void startAnimation(int fps) {
        if (animationTimer != null) animationTimer.stop();
        animationTimer = new javax.swing.Timer(1000 / fps, e -> {
            animation.applyTransformation(this);
        });
        animationTimer.start();
    }

    public void stopAnimation() {
        if (animationTimer != null) animationTimer.stop();
    }

    public boolean isRunning(){
        return this.animationTimer.isRunning();
    }
}

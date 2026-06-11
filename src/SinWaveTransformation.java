import graphics.Object3D;
import rendering.TransformationAnimation;

public class SinWaveTransformation implements TransformationAnimation {


    private int tick = 0;

    @Override
    public void applyTransformation(Object3D object) {
        double ax = Math.sin(Math.toRadians(tick * 1.5));
        double ay = Math.cos(Math.toRadians(tick * 1.5));
        double az = Math.sin(Math.toRadians(tick * 0.8));
        object.rotate(ax, ay, az, 2, false);
        tick++;
    }
}

import graphics.threeD.Object3D;
import rendering.TransformationAnimation;

public class SinWaveTransformation implements TransformationAnimation {

    private int tick = 0;

    @Override
    public void applyTransformation(Object3D object) {
        double t = Math.toRadians(tick * 1.0);
        double tau = 2 * Math.PI;

        double ax = Math.pow(Math.sin(t),              2);
        double ay = Math.pow(Math.sin(t - tau / 3.0),  2);
        double az = Math.pow(Math.sin(t - 2 * tau / 3.0), 2);

        double[] c = object.getCenter();
        object.translate(-c[0], -c[1], -c[2]);
        object.rotate(ax, ay, az, 2, false);
        object.translate(c[0], c[1], c[2]);

        tick++;
    }
}
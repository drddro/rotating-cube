package rendering;

import graphics.Point;
import math.Matrix;
import math.Quaternion;
import math.Vector;
import math.factories.QuaternionFactory;
import math.factories.VectorFactory;

public class Camera {

    private Point position;
    private Quaternion orientation;

    private static final Vector WORLD_FORWARD = VectorFactory.direction(0, 0, -1);
    private static final Vector WORLD_RIGHT = VectorFactory.direction(1, 0, 0);
    private static final Vector WORLD_UP = VectorFactory.direction(0, 1, 0);

    public Camera(){
        this.position = new Point(0, 0, -100);
        this.orientation = QuaternionFactory.fromDegrees(0, 0, -1, 1);
    }

    public void move(double dx, double dy, double dz){
        Vector vec = this.position.toVector();
        vec.setValue(0, vec.getValue(0) + dx);
        vec.setValue(1, vec.getValue(1) + dy);
        vec.setValue(2, vec.getValue(2) + dz);
        this.position.setPoint(vec);
    }

    public void rotate(double x, double y, double z, double angle, boolean isRadians){

    }

    public Matrix getViewMatrix(){
        Matrix rotation = this.orientation.toRotationMatrix();
        Vector forward = rotation.transform(WORLD_FORWARD).getNormal();
        Vector right = rotation.transform(WORLD_RIGHT).getNormal();
        Vector up = rotation.transform(WORLD_UP).getNormal();
    }
}

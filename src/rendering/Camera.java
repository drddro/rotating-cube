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
    private int fov;

    private static final Vector WORLD_FORWARD = VectorFactory.direction(0, 0, -1);
    private static final Vector WORLD_RIGHT = VectorFactory.direction(1, 0, 0);
    private static final Vector WORLD_UP = VectorFactory.direction(0, 1, 0);

    public Camera(){
        this.position = new Point(500, 500, 400);
        this.orientation = QuaternionFactory.fromDegrees(0, 0, -1, 1);
        this.fov = 90;
    }

    public Point getPosition() {
        return position;
    }

    public void setFov(int fov){
        if(fov < 30 || fov > 160) return;
        this.fov = fov;
    }

    public void move(double dx, double dy, double dz){
        Matrix rotation = this.orientation.toRotationMatrix();
        Vector delta = rotation.transform(new Vector(new double[]{dx, dy, dz, 0}));
        Vector pos = this.position.toVector();
        pos.setValue(0, pos.getValue(0) + delta.getValue(0));
        pos.setValue(1, pos.getValue(1) + delta.getValue(1));
        pos.setValue(2, pos.getValue(2) + delta.getValue(2));
        this.position.setPoint(pos);
    }

    public void rotate(Quaternion rotation){
        this.orientation = this.orientation.multiply(rotation).getNormal();
    }

    // <summary>
    // Transforms a world-space Point into 2D screen-space coordinates.
    // Applies the view matrix to convert the point from world space into camera space,
    // then performs a perspective divide (x/z, y/z) to produce the final [x, y] pixel position.
    // </summary>
    public double[] project(Point p, double aspectRatio){
        Matrix viewMatrix = this.getViewMatrix();

        Vector view = viewMatrix.transform(p.toVector());
        Matrix projectionMatrix = this.getProjectionMatrix(aspectRatio);

        Vector clip = projectionMatrix.transform(view);
        double clipW = clip.getValue(3);
        if(clipW <= 0){
            throw new RuntimeException("Error in Camera.project(); clipW was <= 0");
        }

        //NDC = Normalized Device Coordinates
        double xNdc = clip.getValue(0) / clipW;
        double yNdc = clip.getValue(1) / clipW;

        return new double[] {xNdc, yNdc};
    }

    private Matrix getProjectionMatrix(double aspectRatio){
        double f = 1 / Math.tan(Math.toRadians(this.fov / 2.0));
        double A = -1;
        double B = 0;

        double[][] rawMatrix = {
                {f/aspectRatio, 0, 0, 0},
                {0,             f, 0, 0},
                {0,             0, A, B},
                {0,             0,-1, 0}
        };
        return new Matrix(rawMatrix);
    }

    private Matrix getViewMatrix(){
        Matrix rotation = this.orientation.toRotationMatrix();
        Vector eye = this.position.toVector();

        Vector forward = rotation.transform(WORLD_FORWARD).getNormal();
        Vector right   = rotation.transform(WORLD_RIGHT).getNormal();
        Vector up      = rotation.transform(WORLD_UP).getNormal();

        double rx = right.getValue(0),   ry = right.getValue(1),   rz = right.getValue(2);
        double ux = up.getValue(0),      uy = up.getValue(1),      uz = up.getValue(2);
        double fx = forward.getValue(0), fy = forward.getValue(1), fz = forward.getValue(2);

        double[][] rawMatrix = {
            { rx, ry, rz, -right.dot(eye)   },
            { ux, uy, uz, -up.dot(eye)      },
            { fx, fy, fz, -forward.dot(eye) },
            {  0,  0,  0,  1                }
        };
        return new Matrix(rawMatrix);
    }
}

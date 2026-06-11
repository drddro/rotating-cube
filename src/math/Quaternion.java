package math;

import math.factories.QuaternionFactory;

public class Quaternion {

    private double x, y, z, w;

    public Quaternion(double x, double y, double z, double rotationAngleRadians){
        double magnitude = Math.sqrt(x * x + y * y + z * z);
        if(magnitude == 0) throw new ArithmeticException();
        x /= magnitude;
        y /= magnitude;
        z /= magnitude;

        double sinOfAngle = Math.sin(rotationAngleRadians/2);

        this.x = x * sinOfAngle;
        this.y = y * sinOfAngle;
        this.z = z * sinOfAngle;
        this.w = Math.cos(rotationAngleRadians/2);
    }

    private Quaternion(Vector v){
        if(v.getLength() != 4) throw new RuntimeException("Quaternions are vectors of length 4");
        this.x = v.getValue(0);
        this.y = v.getValue(1);
        this.z = v.getValue(2);
        this.w = v.getValue(3);
    }

    public Matrix toRotationMatrix(){
        double xx = x * x;
        double yy = y * y;
        double zz = z * z;
        double ww = w * w;

        double xy = x * y;
        double xz = x * z;
        double yz = y * z;

        double wx = w * x;
        double wy = w * y;
        double wz = w * z;

        double[][] matrix = {
                { ww + xx - yy - zz,  2*xy - 2*wz,        2*xz + 2*wy,        0 },
                { 2*xy + 2*wz,        ww - xx + yy - zz,  2*yz - 2*wx,        0 },
                { 2*xz - 2*wy,        2*yz + 2*wx,        ww - xx - yy + zz,  0 },
                { 0,                  0,                  0,                  1 }
        };
        return new Matrix(matrix);
    }

    public Vector toVector(){
        return new Vector(new double[]{x, y, z, w});
    }

    public Quaternion getNormal(){
        return new Quaternion(this.toVector().getNormal());
    }
}

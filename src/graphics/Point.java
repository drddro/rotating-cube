package graphics;

import math.Matrix;
import math.Vector;
import math.factories.VectorFactory;

public class Point {

    double x, y, z;

    public Point(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point(Vector vector){
        if(vector.getLength() != 4 || vector.getValue(3) != 1){
            throw new RuntimeException();
        }
        this.x = vector.getValue(0);
        this.y = vector.getValue(1);
        this.z = vector.getValue(2);
    }

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Point)) return false;
        Point other = (Point) o;
        return this.x == other.x && this.y == other.y && this.z == other.z;
    }

    public double[] get2DCoordinates(double scale){
        double zShift = this.z * scale;
        return new double[]{x + zShift, y + zShift};
    }

    public void setPoint(Vector vector){
        if(vector.getLength() != 4 || vector.getValue(3) != 1) throw new RuntimeException();
        this.x = vector.getValue(0);
        this.y = vector.getValue(1);
        this.z = vector.getValue(2);
    }

    public double getZ(){ return this.z; }

    public Vector toVector(){
        return VectorFactory.position(x, y, z);
    }

    public void transform(Matrix translation, Matrix rotation, Matrix scale){
        Vector v = this.toVector();
        v.transform(translation, rotation, scale);
        this.setPoint(v);
    }

    public void print(){
        System.out.printf("(x:%.2f, y:.2%f, z:.2%f)", x, y, z);
    }
}

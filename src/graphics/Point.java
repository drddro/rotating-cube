package graphics;

import math.Matrix;
import math.Vector;
import math.factories.VectorFactory;

public class Point {

    private double x, y, z;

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

    private static final double EPSILON = 1e-9;

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Point other)) return false;
        return Math.abs(this.x - other.x) < EPSILON
            && Math.abs(this.y - other.y) < EPSILON
            && Math.abs(this.z - other.z) < EPSILON;
    }

    @Override
    public int hashCode(){
        return java.util.Objects.hash(
            Math.round(this.x / EPSILON),
            Math.round(this.y / EPSILON),
            Math.round(this.z / EPSILON)
        );
    }

    public void setPoint(Vector vector){
        if(vector.getLength() != 4 || vector.getValue(3) != 1) throw new RuntimeException();
        this.x = vector.getValue(0);
        this.y = vector.getValue(1);
        this.z = vector.getValue(2);
    }

    public double getX() { return this.x; }
    public double getY() { return this.y; }
    public double getZ() { return this.z; }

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

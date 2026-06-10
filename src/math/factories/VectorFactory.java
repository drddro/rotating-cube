package math.factories;

import math.Vector;

public class VectorFactory {

    public static Vector position(double a, double b, double c){
        return createVector(a, b, c, 1);
    }

    public static Vector direction(double a, double b, double c){
        return createVector(a, b, c, 0);
    }

    private static Vector createVector(double a, double b, double c, double w){
        return new Vector(new double[] {a, b, c, w});
    }
}

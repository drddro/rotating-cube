package math.factories;

import math.Quaternion;

public class QuaternionFactory {

    public static Quaternion fromDegrees(double x, double y, double z, double degrees){
        double radians = Math.toRadians(degrees);
        return new Quaternion(x, y, z, radians);
    }

    public static Quaternion fromRadians(double x, double y, double z, double radians){
        return new Quaternion(x, y, z, radians);
    }
}

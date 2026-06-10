package math.factories;

import math.Matrix;

public class MatrixFactory {

    public static Matrix translationMatrix(double x, double y, double z){
        double[][] matrix = {
                {1, 0, 0, x},
                {0, 1, 0, y},
                {0, 0, 1, z},
                {0, 0, 0, 1}
        };
        return new Matrix(matrix);
    }

    public static Matrix scalingMatrix(double x, double y, double z){
        double[][] matrix = {
                {x, 0, 0, 0},
                {0, y, 0, 0},
                {0, 0, z, 0},
                {0, 0, 0, 1}
        };
        return new Matrix(matrix);
    }

    public static Matrix identityMatrix(){
        return scalingMatrix(1, 1, 1);
    }
}

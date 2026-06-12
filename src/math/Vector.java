package math;

import math.factories.VectorFactory;

public class Vector {

    private double[] vectorArr;

    public Vector(int length){
        this.vectorArr = new double[length];
    }

    public Vector(double[] vector){
        this.vectorArr = vector;
    }

    public void setValue(int position, double value){
        this.vectorArr[position] = value;
    }

    public double getValue(int position){
        return this.vectorArr[position];
    }

    public int getLength(){
        return this.vectorArr.length;
    }

    public void transform(Matrix translation, Matrix rotation, Matrix scale){
        Vector output = new Vector(this.vectorArr);
        if(translation != null){
            output = translation.transform(output);
        }
        if(rotation != null){
            output = rotation.transform(output);
        }
        if(scale != null){
            output = scale.transform(output);
        }
        this.vectorArr = output.vectorArr;
    }

    public void print(){
        for (double v : vectorArr) {
            System.out.print(v + " ");
        }
        System.out.println();
    }

    public Vector getNormal(){
        double[] normalVectorArr = new double[this.vectorArr.length];

        double squares = 0;
        for (int i = 0; i < this.vectorArr.length; i++) {
            squares += Math.pow(this.vectorArr[i], 2);
        }
        double magnitude = Math.sqrt(squares);

        for (int i = 0; i < this.vectorArr.length; i++) {
            normalVectorArr[i] = this.vectorArr[i] / magnitude;
        }
        return new Vector(normalVectorArr);
    }

    public Vector cross(Vector other){
        if(!(this.is3D() && other.is3D())) throw new ArithmeticException("Cross-product of 2 vectors can only be calculated in 3D");
        if(this.getValue(3) != 0 || other.getValue(3) != 0) throw new RuntimeException("Cross.product can only be calculated from directions");
        double x, y, z;
        x = this.getValue(1) * other.getValue(2) - this.getValue(2) * other.getValue(1);
        y = this.getValue(2) * other.getValue(0) - this.getValue(0) * other.getValue(2);
        z = this.getValue(0) * other.getValue(1) - this.getValue(1) * other.getValue(0);
        return VectorFactory.direction(x, y, z);
    }

    private boolean is3D(){
        return this.getLength() == 4;
    }

    public double dot(Vector other){
        if(this.getLength() != other.getLength()) throw new ArithmeticException("To calculate the dot-product of 2 vectors they need to have the same dimensions");
        double output = 0;
        for (int i = 0; i < this.vectorArr.length; i++) {
            output += this.vectorArr[i] * other.vectorArr[i];
        }
        return output;
    }

    public Vector negate(){
        double[] rawVec = new double[this.vectorArr.length];
        for (int i = 0; i < this.vectorArr.length; i++) {
            rawVec[i] = -this.vectorArr[i];
        }
        return new Vector(rawVec);
    }

    public Vector subtract(Vector other) {
        if(this.getLength() != other.getLength()) throw new RuntimeException();
        double[] rawVec = new double[this.vectorArr.length];
        for (int i = 0; i < this.vectorArr.length; i++) {
            rawVec[i] = this.vectorArr[i] - other.vectorArr[i];
        }
        return new Vector(rawVec);
    }
}

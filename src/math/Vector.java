package math;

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


}

package math;

public class Matrix {

    private final double[][] matrix;

    public Matrix(int width, int height){
        this.matrix = new double[width][height];
    }

    public Matrix(double[][] matrix){
        this.matrix = matrix;
    }

    public void setValue(int posI, int posJ, double value){
        this.matrix[posI][posJ] = value;
    }

    public double getValue(int posI, int posJ){
        return this.matrix[posI][posJ];
    }

    public Vector transform(Vector vector){
        if(vector.getLength() != this.matrix[0].length) throw new RuntimeException();
        Vector output = new Vector(this.matrix.length);
        for (int i = 0; i < this.matrix.length; i++) {
            double rowSum = this.dotProduct(i, vector);
            output.setValue(i, rowSum);
        }
        return output;
    }

    public void print(){
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private double dotProduct(int rowIndex, Vector vector){
        double[] row = this.matrix[rowIndex];
        double output = 0;
        for (int i = 0; i < row.length; i++) {
            output += vector.getValue(i) * row[i];
        }
        return output;
    }

    public Matrix transpose(){
        double[][] transposed = new double[this.matrix[0].length][this.matrix.length];
        for (int i = 0; i < this.matrix.length; i++) {
            for (int j = 0; j < this.matrix[i].length; j++) {
                transposed[j][i] = this.matrix[i][j];
            }
        }
        return new Matrix(transposed);
    }

    public Matrix multiply(Matrix other){
        int aRows = this.matrix.length;
        int aCols = this.matrix[0].length;
        int bCols = other.matrix[0].length;
        if(aCols != other.matrix.length) throw new ArithmeticException("Matrix dimensions incompatible for multiplication");
        double[][] result = new double[aRows][bCols];
        for(int i = 0; i < aRows; i++){
            for(int j = 0; j < bCols; j++){
                for(int k = 0; k < aCols; k++){
                    result[i][j] += this.matrix[i][k] * other.matrix[k][j];
                }
            }
        }
        return new Matrix(result);
    }
}

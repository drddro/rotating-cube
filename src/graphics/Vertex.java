package graphics;

import math.Matrix;

public class Vertex {

    private Point from, to;

    public Vertex(Point from, Point to){
        this.from = from;
        this.to = to;
    }

    public Point getFrom(){
        return this.from;
    }

    public Point getTo(){
        return this.to;
    }

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Vertex)) return false;
        Vertex other = (Vertex) o;
        if(this.from.equals(other.getFrom())){
            return this.to.equals(other.getTo());
        }else{
            return this.from.equals(other.getTo()) && this.to.equals(other.getFrom());
        }
    }

    public void transform(Matrix translation, Matrix rotation, Matrix scale){
        this.from.transform(translation, rotation, scale);
        this.to.transform(translation, rotation, scale);
    }

    public void print(){
        this.from.print();
        System.out.print("\t");
        this.to.print();
        System.out.println();
    }
}

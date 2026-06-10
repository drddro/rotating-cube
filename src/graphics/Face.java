package graphics;

import math.Matrix;

import java.awt.*;
import java.util.List;

public class Face {

    private List<Vertex> vertices;
    private Color color;

    public Face(List<Vertex> vertices){
        this.vertices = vertices;
        this.color = Color.BLACK;
    }

    public void transform(Matrix translation, Matrix rotation, Matrix scale){
        for(Vertex v : this.vertices){
            v.transform(translation, rotation, scale);
        }
    }

    public List<Vertex> getVertices(){
        return this.vertices;
    }

    public void print(){
        System.out.println();
        System.out.println("Face:");
        for(Vertex v : this.vertices){
            v.print();
        }
    }

    public void setColor(Color c){
        this.color = c;
    }

    public Color getColor(){
        return this.color;
    }
}

package graphics;

import math.Matrix;
import math.Vector;

import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public Vector getNormal(){
        Vector first = this.vertices.getFirst().toVector();
        Vector last = this.vertices.getLast().toVector();
        return first.cross(last);
    }

    public Point getCenter(){
        Set<Point> corners = getCorners();
        double cx = corners.stream().mapToDouble(Point::getX).average().orElse(0);
        double cy = corners.stream().mapToDouble(Point::getY).average().orElse(0);
        double cz = corners.stream().mapToDouble(Point::getZ).average().orElse(0);
        return new Point(cx, cy, cz);
    }

    public Set<Point> getCorners(){
        HashSet<Point> corners = new HashSet<>();
        for(Vertex v : this.vertices){
            corners.add(v.getFrom());
            corners.add(v.getTo());
        }
        return corners;
    }
}

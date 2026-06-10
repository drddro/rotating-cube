package graphics.factories;

import graphics.Face;
import graphics.Point;
import graphics.Vertex;

import java.util.ArrayList;
import java.util.List;

public class FaceFactory {

    public static Face fromPoints(List<Point> points){
        List<Vertex> vertices = generateVerticesFromPoints(points);
        return new Face(vertices);
    }

    private static List<Vertex> generateVerticesFromPoints(List<Point> points){
        List<Vertex> output = new ArrayList<>();
        for (int i = 0; i < points.size() - 1; i++) {
            Vertex v = new Vertex(points.get(i), points.get(i + 1));
            output.add(v);
        }
        Vertex last = new Vertex(points.getLast(), points.getFirst());
        output.add(last);
        return output;
    }
}

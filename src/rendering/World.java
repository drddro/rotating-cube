package rendering;

import graphics.Face;
import graphics.Object3D;
import graphics.Point;
import graphics.Vertex;
import math.Vector;
import math.factories.VectorFactory;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class World extends JPanel {

    private final Camera camera;

    private Object3D object;

    public World(){
        this.camera = new Camera();
    }

    public void setObject(Object3D object){
        this.object = object;
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        int width = this.getWidth(), height = this.getHeight();
        double aspectRatio = (double) width / height;

        for(Face face : this.object.getFaces()){
            Vector faceNormal = face.getNormal();
            Point faceCenter = face.getCenter();
            Vector toCamera = VectorFactory.direction(
                this.camera.getPosition().getX() - faceCenter.getX(),
                this.camera.getPosition().getY() - faceCenter.getY(),
                this.camera.getPosition().getZ() - faceCenter.getZ()
            );
            if(faceNormal.dot(toCamera) <= 0) continue;
            LinkedList<double[]> displayCoords = new LinkedList<>();
            for(Vertex v : face.getVertices()){
                Point from = v.getFrom();
                double[] normalizedDisplCoords = this.camera.project(from, aspectRatio);
                double screenX = (1 + normalizedDisplCoords[0]) / 2.0 * width;
                double screenY = (1 - normalizedDisplCoords[1]) / 2.0 * height;
                displayCoords.add(new double[] {screenX, screenY});
            }

            Polygon poly = new Polygon();
            for (double[] coord : displayCoords){
                poly.addPoint((int) coord[0], (int) coord[1]);
            }
            g.setColor(face.getColor());
            g.fillPolygon(poly);
        }
    }
}

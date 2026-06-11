package rendering;

import graphics.Face;
import graphics.Object3D;
import graphics.Vertex;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RenderPanel extends JPanel {


    private Object3D objectToRender;

    public RenderPanel(Object3D objectToRender){
        this.objectToRender = objectToRender;
        super.setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        double zShift = 0.5;

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;
        List<Face> sorted = new ArrayList<>(objectToRender.getFaces());
        sorted.sort(Comparator.comparingDouble(face -> {
            double sum = 0;
            for(Vertex v : face.getVertices()) sum += v.getFrom().getZ();
            return sum / face.getVertices().size();
        }));

        for(Face face: sorted){
            List<Vertex> verts = face.getVertices();
            int n = verts.size();
            int[] xPoints = new int[n];
            int[] yPoints = new int[n];

            for(int i = 0; i < n; i++){
                double[] coords = verts.get(i).getFrom().get2DCoordinates(zShift);
                xPoints[i] = (int) coords[0] + cx;
                yPoints[i] = (int) coords[1] + cy;
            }

            g.setColor(face.getColor());
            g.fillPolygon(xPoints, yPoints, n);
            g.setColor(Color.BLACK);
            g.drawPolygon(xPoints, yPoints, n);
        }
    }
}

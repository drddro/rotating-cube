import graphics.Face;
import graphics.Object3D;
import graphics.Point;
import graphics.factories.FaceFactory;
import math.Matrix;
import math.factories.MatrixFactory;
import math.factories.QuaternionFactory;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Object3D cube = getCube();
        Matrix transformation = MatrixFactory.translationMatrix(-1.5, -1.5, -1.5);
        Matrix scaling = MatrixFactory.scalingMatrix(100, 100, 100);
        cube.transform(transformation, null, scaling);

        Renderer renderer = new Renderer(cube);
        renderer.setBackground(Color.WHITE);

        JFrame frame = createFrame();
        frame.add(renderer);
        frame.setVisible(true);

        double t = 0;
        double speed = 0.03;
        while(true){
            double nx = Math.sin(t);
            double ny = Math.sin(t + 2 * Math.PI / 3);
            double nz = Math.sin(t + 4 * Math.PI / 3);
            Matrix rotation = QuaternionFactory.fromDegrees(nx, ny, nz, 5).toRotationMatrix();

            double[] c = cube.getCenter();
            Matrix toOrigin = MatrixFactory.translationMatrix(-c[0], -c[1], -c[2]);
            Matrix toCenter = MatrixFactory.translationMatrix(c[0], c[1], c[2]);
            cube.transform(toOrigin, rotation, null);
            cube.transform(toCenter, null, null);
            renderer.repaint();
            t += speed;
            Thread.sleep(50);
        }
    }

    private static JFrame createFrame(){
        JFrame frame = new JFrame("Rotating Cube");
        frame.setSize(1000, 1000);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        return frame;
    }

    private static Object3D getPyramid(){
        Point a = new Point(1, 1, 1);
        Point b = new Point(1, 2, 1);
        Point c = new Point(2, 2, 1);
        Point d = new Point(2, 1, 1);
        Point apex = new Point(1.5, 1.5, 2.5);

        Face base = FaceFactory.fromPoints(List.of(a, b, c, d));
        Face sideA = FaceFactory.fromPoints(List.of(a, b, apex));
        Face sideB = FaceFactory.fromPoints(List.of(b, c, apex));
        Face sideC = FaceFactory.fromPoints(List.of(c, d, apex));
        Face sideD = FaceFactory.fromPoints(List.of(d, a, apex));

        base.setColor(Color.LIGHT_GRAY);
        sideA.setColor(Color.RED);
        sideB.setColor(Color.BLUE);
        sideC.setColor(Color.GREEN);
        sideD.setColor(Color.YELLOW);

        return new Object3D(new ArrayList<>(List.of(base, sideA, sideB, sideC, sideD)));
    }

    private static Face createFaceFromPoints(Point one, Point two, Point three, Point four){
        List<Point> points = new ArrayList<>();
        points.add(one);
        points.add(two);
        points.add(three);
        points.add(four);
        return FaceFactory.fromPoints(points);
    }

    private static Object3D getCube(){
        Point a, b, c, d, e, f, g, h;
        a = new Point(1, 1, 1);
        b = new Point(1, 2, 1);
        c = new Point(2, 2, 1);
        d = new Point(2, 1, 1);

        e = new Point(1, 1, 2);
        f = new Point(1, 2, 2);
        g = new Point(2, 2, 2);
        h = new Point(2, 1, 2);

        Face A, B, C, D, E, F;
        A = createFaceFromPoints(a, b, c, d);
        B = createFaceFromPoints(d, c, g, h);
        C = createFaceFromPoints(b, c, g, f);
        D = createFaceFromPoints(e, f, g, h);
        E = createFaceFromPoints(a, b, f, e);
        F = createFaceFromPoints(a, e, h, d);

        A.setColor(Color.lightGray);
        B.setColor(Color.BLUE);
        C.setColor(Color.GREEN);
        D.setColor(Color.YELLOW);
        E.setColor(Color.RED);
        F.setColor(Color.ORANGE);

        List<Face> faces = new ArrayList<>();
        faces.add(A);
        faces.add(B);
        faces.add(C);
        faces.add(D);
        faces.add(E);
        faces.add(F);

        return new Object3D(faces);
    }
}
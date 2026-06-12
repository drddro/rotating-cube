package graphics.factories;

import graphics.AnimatedObject3D;
import graphics.Face;
import graphics.Object3D;
import graphics.Point;
import math.Matrix;
import math.factories.MatrixFactory;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Object3DFactory {

    public static Object3D getPyramid(){
        Point a = new Point(1, 1, 1);
        Point b = new Point(1, 2, 1);
        Point c = new Point(2, 2, 1);
        Point d = new Point(2, 1, 1);
        Point apex = new Point(1.5, 1.5, 2.5);

        Face base = FaceFactory.fromPoints(List.of(d, c, b, a));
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

    public static Object3D getCube(){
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
        A = createFaceFrom4Points(d, c, b, a); // front  (z=1) normal: (0,0,-1)
        B = createFaceFrom4Points(h, g, c, d); // right  (x=2) normal: (1,0,0)
        C = createFaceFrom4Points(b, c, g, f); // top    (y=2) normal: (0,1,0)
        D = createFaceFrom4Points(e, f, g, h); // back   (z=2) normal: (0,0,1)
        E = createFaceFrom4Points(a, b, f, e); // left   (x=1) normal: (-1,0,0)
        F = createFaceFrom4Points(a, e, h, d); // bottom (y=1) normal: (0,-1,0)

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

    public static AnimatedObject3D createAnimated(Object3D obj){
        return AnimatedObject3D.from(obj);
    }

    public static Object3D getSphere(double radius, int stacks, int slices) {
        // UV sphere: stacks = latitude divisions, slices = longitude divisions
        Point[][] grid = new Point[stacks + 1][slices + 1];
        for (int i = 0; i <= stacks; i++) {
            double phi = Math.PI * i / stacks; // 0 (north pole) to PI (south pole)
            for (int j = 0; j <= slices; j++) {
                double theta = 2 * Math.PI * j / slices;
                double x = radius * Math.sin(phi) * Math.cos(theta);
                double y = radius * Math.cos(phi);
                double z = radius * Math.sin(phi) * Math.sin(theta);
                grid[i][j] = new Point(x, y, z);
            }
        }

        List<Face> faces = new ArrayList<>();
        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.CYAN, Color.MAGENTA};

        for (int i = 0; i < stacks; i++) {
            for (int j = 0; j < slices; j++) {
                Point tl = grid[i][j];
                Point tr = grid[i][j + 1];
                Point bl = grid[i + 1][j];
                Point br = grid[i + 1][j + 1];
                Color color = colors[(i * slices + j) % colors.length];

                if (i == 0) {
                    // top cap: single triangle
                    Face f = FaceFactory.fromPoints(List.of(tl, br, bl));
                    f.setColor(color);
                    faces.add(f);
                } else if (i == stacks - 1) {
                    // bottom cap: single triangle
                    Face f = FaceFactory.fromPoints(List.of(tl, tr, br));
                    f.setColor(color);
                    faces.add(f);
                } else {
                    // quad split into two triangles
                    Face f1 = FaceFactory.fromPoints(List.of(tl, tr, br));
                    Face f2 = FaceFactory.fromPoints(List.of(tl, br, bl));
                    f1.setColor(color);
                    f2.setColor(color);
                    faces.add(f1);
                    faces.add(f2);
                }
            }
        }

        return new Object3D(faces);
    }

    public static Object3D getSphere(double radius) {
        return getSphere(radius, 16, 16);
    }

    private static Face createFaceFrom4Points(Point one, Point two, Point three, Point four){
        List<Point> points = new ArrayList<>();
        points.add(one);
        points.add(two);
        points.add(three);
        points.add(four);
        return FaceFactory.fromPoints(points);
    }

}

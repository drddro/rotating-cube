package graphics.factories;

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
        A = createFaceFrom4Points(a, b, c, d);
        B = createFaceFrom4Points(d, c, g, h);
        C = createFaceFrom4Points(b, c, g, f);
        D = createFaceFrom4Points(e, f, g, h);
        E = createFaceFrom4Points(a, b, f, e);
        F = createFaceFrom4Points(a, e, h, d);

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

    private static Face createFaceFrom4Points(Point one, Point two, Point three, Point four){
        List<Point> points = new ArrayList<>();
        points.add(one);
        points.add(two);
        points.add(three);
        points.add(four);
        return FaceFactory.fromPoints(points);
    }

}

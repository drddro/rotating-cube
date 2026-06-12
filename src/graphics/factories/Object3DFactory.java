package graphics.factories;

import graphics.threeD.AnimatedObject3D;
import graphics.Face;
import graphics.threeD.Object3D;
import graphics.Point;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Object3DFactory {

    public static Object3D getPyramid(double size) {
        double h = size / 2;
        Point a = new Point(-h, -h, -h);
        Point b = new Point(-h,  h, -h);
        Point c = new Point( h,  h, -h);
        Point d = new Point( h, -h, -h);
        Point apex = new Point(0, 0, h);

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

    public static Object3D getPyramid() { return getPyramid(1.0); }

    public static Object3D getCube(double size) {
        double h = size / 2;
        Point a, b, c, d, e, f, g, ht;
        a = new Point(-h, -h, -h);
        b = new Point(-h,  h, -h);
        c = new Point( h,  h, -h);
        d = new Point( h, -h, -h);

        e  = new Point(-h, -h,  h);
        f  = new Point(-h,  h,  h);
        g  = new Point( h,  h,  h);
        ht = new Point( h, -h,  h);

        Face A, B, C, D, E, F;
        A = createFaceFrom4Points(d,  c,  b,  a ); // front  (-z) normal: (0,0,-1)
        B = createFaceFrom4Points(ht, g,  c,  d ); // right  (+x) normal: (1,0,0)
        C = createFaceFrom4Points(b,  c,  g,  f ); // top    (+y) normal: (0,1,0)
        D = createFaceFrom4Points(e,  f,  g,  ht); // back   (+z) normal: (0,0,1)
        E = createFaceFrom4Points(a,  b,  f,  e ); // left   (-x) normal: (-1,0,0)
        F = createFaceFrom4Points(a,  e,  ht, d ); // bottom (-y) normal: (0,-1,0)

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

    public static Object3D getCube() { return getCube(1.0); }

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
                    Face f = FaceFactory.fromPoints(List.of(tl, bl, br));
                    f.setColor(color);
                    faces.add(f);
                } else if (i == stacks - 1) {
                    // bottom cap: single triangle
                    Face f = FaceFactory.fromPoints(List.of(tl, br, tr));
                    f.setColor(color);
                    faces.add(f);
                } else {
                    // quad split into two triangles
                    Face f1 = FaceFactory.fromPoints(List.of(tl, br, tr));
                    Face f2 = FaceFactory.fromPoints(List.of(tl, bl, br));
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

    // Torus: tube of radius tubeRadius orbiting at distance ringRadius from center
    public static Object3D getTorus(double ringRadius, double tubeRadius, int ringSegments, int tubeSegments) {
        Point[][] grid = new Point[ringSegments + 1][tubeSegments + 1];
        for (int i = 0; i <= ringSegments; i++) {
            double theta = 2 * Math.PI * i / ringSegments;
            for (int j = 0; j <= tubeSegments; j++) {
                double phi = 2 * Math.PI * j / tubeSegments;
                double x = (ringRadius + tubeRadius * Math.cos(phi)) * Math.cos(theta);
                double y = tubeRadius * Math.sin(phi);
                double z = (ringRadius + tubeRadius * Math.cos(phi)) * Math.sin(theta);
                grid[i][j] = new Point(x, y, z);
            }
        }

        List<Face> faces = new ArrayList<>();
        Color[] colors = {Color.CYAN, Color.MAGENTA, Color.ORANGE, Color.GREEN, Color.YELLOW, Color.PINK};
        for (int i = 0; i < ringSegments; i++) {
            for (int j = 0; j < tubeSegments; j++) {
                Point tl = grid[i][j], tr = grid[i][j + 1];
                Point bl = grid[i + 1][j], br = grid[i + 1][j + 1];
                Color color = colors[(i + j) % colors.length];
                Face f1 = FaceFactory.fromPoints(List.of(tl, br, tr));
                Face f2 = FaceFactory.fromPoints(List.of(tl, bl, br));
                f1.setColor(color); f2.setColor(color);
                faces.add(f1); faces.add(f2);
            }
        }
        return new Object3D(faces);
    }

    public static Object3D getTorus(double ringRadius, double tubeRadius) {
        return getTorus(ringRadius, tubeRadius, 32, 16);
    }

    // Icosahedron: 20 equilateral triangle faces
    public static Object3D getIcosahedron(double radius) {
        double phi = (1 + Math.sqrt(5)) / 2;
        double s = radius / Math.sqrt(1 + phi * phi);
        double t = phi * s;

        Point[] v = {
            new Point(-s,  t,  0), new Point( s,  t,  0), new Point(-s, -t,  0), new Point( s, -t,  0),
            new Point( 0, -s,  t), new Point( 0,  s,  t), new Point( 0, -s, -t), new Point( 0,  s, -t),
            new Point( t,  0, -s), new Point( t,  0,  s), new Point(-t,  0, -s), new Point(-t,  0,  s)
        };

        int[][] triangles = {
            {0,11,5},{0,5,1},{0,1,7},{0,7,10},{0,10,11},
            {1,5,9},{5,11,4},{11,10,2},{10,7,6},{7,1,8},
            {3,9,4},{3,4,2},{3,2,6},{3,6,8},{3,8,9},
            {4,9,5},{2,4,11},{6,2,10},{8,6,7},{9,8,1}
        };

        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.CYAN,
                          Color.MAGENTA, Color.ORANGE, Color.PINK, Color.WHITE, Color.LIGHT_GRAY};
        List<Face> faces = new ArrayList<>();
        for (int i = 0; i < triangles.length; i++) {
            Face f = FaceFactory.fromPoints(List.of(v[triangles[i][0]], v[triangles[i][2]], v[triangles[i][1]]));
            f.setColor(colors[i % colors.length]);
            faces.add(f);
        }
        return new Object3D(faces);
    }

    // Cylinder: flat top/bottom caps + quad side strip
    public static Object3D getCylinder(double radius, double height, int segments) {
        List<Face> faces = new ArrayList<>();
        Color[] colors = {Color.BLUE, Color.CYAN, Color.GREEN, Color.YELLOW, Color.ORANGE, Color.RED};

        Point topCenter    = new Point(0,  height / 2, 0);
        Point bottomCenter = new Point(0, -height / 2, 0);

        Point[] topRing    = new Point[segments];
        Point[] bottomRing = new Point[segments];
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            double x = radius * Math.cos(angle), z = radius * Math.sin(angle);
            topRing[i]    = new Point(x,  height / 2, z);
            bottomRing[i] = new Point(x, -height / 2, z);
        }

        for (int i = 0; i < segments; i++) {
            int next = (i + 1) % segments;
            Color color = colors[i % colors.length];

            // side quad (two triangles)
            Face s1 = FaceFactory.fromPoints(List.of(bottomRing[i], bottomRing[next], topRing[next]));
            Face s2 = FaceFactory.fromPoints(List.of(bottomRing[i], topRing[next], topRing[i]));
            s1.setColor(color); s2.setColor(color);
            faces.add(s1); faces.add(s2);

            // top cap triangle
            Face top = FaceFactory.fromPoints(List.of(topCenter, topRing[i], topRing[next]));
            top.setColor(Color.LIGHT_GRAY);
            faces.add(top);

            // bottom cap triangle
            Face bot = FaceFactory.fromPoints(List.of(bottomCenter, bottomRing[next], bottomRing[i]));
            bot.setColor(Color.DARK_GRAY);
            faces.add(bot);
        }
        return new Object3D(faces);
    }

    public static Object3D getCylinder(double radius, double height) {
        return getCylinder(radius, height, 24);
    }

    // Cone: circular base + triangular side faces meeting at apex
    public static Object3D getCone(double radius, double height, int segments) {
        List<Face> faces = new ArrayList<>();
        Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.MAGENTA};

        Point apex       = new Point(0, height / 2, 0);
        Point baseCenter = new Point(0, -height / 2, 0);

        Point[] ring = new Point[segments];
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            ring[i] = new Point(radius * Math.cos(angle), -height / 2, radius * Math.sin(angle));
        }

        for (int i = 0; i < segments; i++) {
            int next = (i + 1) % segments;
            Color color = colors[i % colors.length];

            Face side = FaceFactory.fromPoints(List.of(apex, ring[i], ring[next]));
            side.setColor(color);
            faces.add(side);

            Face base = FaceFactory.fromPoints(List.of(baseCenter, ring[next], ring[i]));
            base.setColor(Color.DARK_GRAY);
            faces.add(base);
        }
        return new Object3D(faces);
    }

    public static Object3D getCone(double radius, double height) {
        return getCone(radius, height, 24);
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

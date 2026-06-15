package rendering;

import graphics.Face;
import graphics.factories.Object3DFactory;
import graphics.threeD.AnimatedObject3D;
import graphics.threeD.Object3D;
import graphics.Point;
import graphics.Vertex;
import math.Vector;
import math.factories.QuaternionFactory;
import math.factories.VectorFactory;
import rendering.animations.SinWaveTransformation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;

public class World extends JPanel implements KeyListener{

    private static final List<Supplier<Object3D>> SHAPES = List.of(
        () -> Object3DFactory.getSphere(50, 32, 32),
        () -> Object3DFactory.getTorus(40, 15),
        () -> Object3DFactory.getIcosahedron(50),
        () -> Object3DFactory.getCylinder(30, 80),
        () -> Object3DFactory.getCone(40, 80),
        () -> Object3DFactory.getCube(80),
        () -> Object3DFactory.getPyramid(80)
    );

    private final Camera camera;
    private Object3D object;
    private int shapeIndex = 0;

    public World(){
        this.camera = new Camera();
        this.addKeyListener(this);
        this.setFocusable(true);
        loadShape(0);
    }

    public void setObject(Object3D object){
        this.object = object;
    }

    private void loadShape(int index) {
        if (this.object instanceof AnimatedObject3D animated) animated.stopAnimation();
        AnimatedObject3D next = Object3DFactory.createAnimated(SHAPES.get(index).get());
        next.translate(500, 500, 500);
        next.setAnimation(new SinWaveTransformation());
        next.startAnimation(60);
        this.object = next;
    }

    private void nextShape() {
        shapeIndex = (shapeIndex + 1) % SHAPES.size();
        loadShape(shapeIndex);
    }

    private void previousShape() {
        shapeIndex = (shapeIndex - 1 + SHAPES.size()) % SHAPES.size();
        loadShape(shapeIndex);
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        int width = this.getWidth(), height = this.getHeight();
        double aspectRatio = (double) width / height;

        double camX = this.camera.getPosition().getX();
        double camY = this.camera.getPosition().getY();
        double camZ = this.camera.getPosition().getZ();

        List<Face> sorted = new ArrayList<>(this.object.getFaces());
        sorted.sort(Comparator.comparingDouble((Face face) -> {
            Point c = face.getCenter();
            double dx = c.getX() - camX, dy = c.getY() - camY, dz = c.getZ() - camZ;
            return -(dx * dx + dy * dy + dz * dz);
        }));

        for(Face face : sorted){
            Vector faceNormal = face.getNormal();
            Point faceCenter = face.getCenter();
            Vector toCamera = VectorFactory.direction(
                camX - faceCenter.getX(),
                camY - faceCenter.getY(),
                camZ - faceCenter.getZ()
            );
            if(faceNormal.dot(toCamera) <= 0) continue;
            LinkedList<double[]> displayCoords = new LinkedList<>();
            boolean behindCamera = false;
            for(Vertex v : face.getVertices()){
                Point from = v.getFrom();
                double[] normalizedDisplCoords = this.camera.project(from, aspectRatio);
                if(normalizedDisplCoords == null){ behindCamera = true; break; }
                double screenX = (1 + normalizedDisplCoords[0]) / 2.0 * width;
                double screenY = (1 - normalizedDisplCoords[1]) / 2.0 * height;
                displayCoords.add(new double[] {screenX, screenY});
            }
            if(behindCamera) continue;

            Polygon poly = new Polygon();
            for (double[] coord : displayCoords){
                poly.addPoint((int) coord[0], (int) coord[1]);
            }
            g.setColor(face.getColor());
            g.fillPolygon(poly);
        }
    }

    private void toggleAnimation(){
        if(!(this.object instanceof AnimatedObject3D)) return;
        AnimatedObject3D animatedObject = (AnimatedObject3D) object;
        if(animatedObject.isRunning()){
            animatedObject.stopAnimation();
        }else{
            animatedObject.startAnimation(60);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_SPACE -> this.toggleAnimation();
            case KeyEvent.VK_A -> this.camera.move(-1, 0, 0);
            case KeyEvent.VK_D -> this.camera.move(1,0,0);
            case KeyEvent.VK_W -> this.camera.move(0, 1, 0);
            case KeyEvent.VK_S -> this.camera.move(0, -1, 0);
            case KeyEvent.VK_Q -> this.camera.move(0, 0, -1);
            case KeyEvent.VK_E -> this.camera.move(0, 0, 1);
            case KeyEvent.VK_LEFT  -> this.camera.rotate(QuaternionFactory.fromDegrees(0, 1, 0,  2));
            case KeyEvent.VK_RIGHT -> this.camera.rotate(QuaternionFactory.fromDegrees(0, 1, 0, -2));
            case KeyEvent.VK_UP    -> this.camera.rotate(QuaternionFactory.fromDegrees(1, 0, 0,  2));
            case KeyEvent.VK_DOWN  -> this.camera.rotate(QuaternionFactory.fromDegrees(1, 0, 0, -2));
            case KeyEvent.VK_Y     -> this.camera.rotate(QuaternionFactory.fromDegrees(0, 0, 1,  2));
            case KeyEvent.VK_C     -> this.camera.rotate(QuaternionFactory.fromDegrees(0, 0, 1, -2));
            case KeyEvent.VK_O -> this.previousShape();
            case KeyEvent.VK_P -> this.nextShape();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
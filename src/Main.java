import graphics.threeD.AnimatedObject3D;
import graphics.threeD.Object3D;
import graphics.factories.Object3DFactory;
import rendering.Renderer;

import javax.swing.Timer;
import java.util.List;
import java.util.function.Supplier;

public class Main {

    private static final List<Supplier<Object3D>> SHAPES = List.of(
        () -> Object3DFactory.getSphere(50, 32, 32),
        () -> Object3DFactory.getTorus(40, 15),
        () -> Object3DFactory.getIcosahedron(50),
        () -> Object3DFactory.getCylinder(30, 80),
        () -> Object3DFactory.getCone(40, 80),
        () -> Object3DFactory.getCube(80),
        () -> Object3DFactory.getPyramid(80)
    );

    public static void main(String[] args) {
        int[] index = {0};
        AnimatedObject3D[] current = {nextShape(index[0])};
        current[0].startAnimation(new SinWaveTransformation(), 60);

        Renderer renderer = new Renderer();
        renderer.setWindowSize(1000, 1000);
        renderer.setRenderObject3D(current[0]);
        renderer.init();

        new Timer(10_000, e -> {
            current[0].stopAnimation();
            index[0] = (index[0] + 1) % SHAPES.size();
            current[0] = nextShape(index[0]);
            renderer.setRenderObject3D(current[0]);
            current[0].startAnimation(new SinWaveTransformation(), 60);
        }).start();

        while (true) {
            renderer.render();
        }
    }

    private static AnimatedObject3D nextShape(int index) {
        AnimatedObject3D obj = Object3DFactory.createAnimated(SHAPES.get(index).get());
        obj.translate(500, 500, 500);
        return obj;
    }
}

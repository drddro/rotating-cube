import graphics.AnimatedObject3D;
import graphics.factories.Object3DFactory;
import rendering.Renderer;


public class Main {
    public static void main(String[] args) {
        AnimatedObject3D cube = Object3DFactory.createAnimated(Object3DFactory.getSphere(1.0));
        cube.translate(0, 0, 5);
        Renderer renderer = new Renderer();
        renderer.setWindowSize(1000, 1000);

        renderer.setRenderObject3D(cube);
        cube.startAnimation(new SinWaveTransformation(), 60);

        renderer.init();
        while(true){
            renderer.render();
        }
    }
}
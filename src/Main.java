import rendering.Renderer;

import javax.swing.Timer;

public class Main {

    public static void main(String[] args) {
        Renderer renderer = new Renderer();
        renderer.setWindowSize(1000, 1000);
        renderer.init();

        new Timer(1000 / 60, e -> renderer.render()).start();
    }
}

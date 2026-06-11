import graphics.Object3D;
import graphics.factories.Object3DFactory;
import rendering.RenderFrame;
import rendering.RenderPanel;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Object3D cube = Object3DFactory.getCube().translate(-1.5, -1.5, -1.5).scale(100, 100, 100);
        RenderPanel panel = new RenderPanel(cube);
        RenderFrame frame = new RenderFrame(1000, 1000);
        frame.add(panel);
        frame.setVisible(true);

        panel.startAnimation(
                new SinWaveTransformation(),
                60
        );
    }
}
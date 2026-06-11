import graphics.Object3D;
import graphics.factories.Object3DFactory;
import math.Matrix;
import math.factories.MatrixFactory;
import math.factories.QuaternionFactory;
import rendering.RenderFrame;
import rendering.RenderPanel;

import javax.swing.*;
import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Object3D cube = Object3DFactory.getCube().translate(-1.5, -1.5, -1.5).scale(100, 100, 100);
        RenderPanel panel = new RenderPanel(cube);
        RenderFrame frame = new RenderFrame(1000, 1000);
        frame.add(panel);
        /*
        */
    }

}
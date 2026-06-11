package rendering;

import math.Matrix;
import math.factories.QuaternionFactory;

import javax.swing.*;

public class RenderFrame extends JFrame {

    public RenderFrame(int width, int height){
        super("Rotating Object");
        super.setSize(width, height);
        super.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

}

package graphics.threeD;

import graphics.Face;
import graphics.Point;
import graphics.Vertex;
import math.Matrix;
import math.Quaternion;
import math.factories.MatrixFactory;
import math.factories.QuaternionFactory;

import java.util.IdentityHashMap;
import java.util.List;

public class Object3D {

    private List<Face> faces;

    public Object3D(List<Face> faces){
        this.faces = faces;
    }

    public void transform(Matrix translation, Matrix rotation, Matrix scale){
        IdentityHashMap<Point, Boolean> seen = new IdentityHashMap<>();
        for (Face face : this.faces) {
            for (Vertex v : face.getVertices()) {
                for (Point p : new Point[]{v.getFrom(), v.getTo()}) {
                    if (!seen.containsKey(p)) {
                        seen.put(p, Boolean.TRUE);
                        p.transform(translation, rotation, scale);
                    }
                }
            }
        }
    }

    public Object3D scale(double x, double y, double z){
        Matrix scale = MatrixFactory.scalingMatrix(x, y, z);
        this.transform(null, null, scale);
        return this;
    }

    public Object3D translate(double x, double y, double z){
        Matrix translate = MatrixFactory.translationMatrix(x, y, z);
        this.transform(translate, null, null);
        return this;
    }

    public Object3D rotate(double x, double y, double z, double angle, boolean isRadians){
        Quaternion quat;
        if(isRadians){
            quat = QuaternionFactory.fromRadians(x, y, z, angle);
        } else {
            quat = QuaternionFactory.fromDegrees(x, y, z, angle);
        }
        Matrix rotation = quat.toRotationMatrix();
        this.transform(null, rotation, null);
        return this;
    }

    public double[] getCenter(){
        IdentityHashMap<Point, Boolean> seen = new IdentityHashMap<>();
        double sx = 0, sy = 0, sz = 0;
        for(Face face : this.faces){
            for(Vertex v : face.getVertices()){
                for(Point p : new Point[]{v.getFrom(), v.getTo()}){
                    if(!seen.containsKey(p)){
                        seen.put(p, Boolean.TRUE);
                        sx += p.getX(); sy += p.getY(); sz += p.getZ();
                    }
                }
            }
        }
        int n = seen.size();
        return new double[]{sx / n, sy / n, sz / n};
    }

    public List<Face> getFaces(){
        return this.faces;
    }

    public void print(){
        for(Face f : this.faces){
            f.print();
        }
    }

}


public class ShapeArray {

    public static void main(String[] args) {

        Sphere sphere = new Sphere(8.0);
        Cylinder cylinder = new Cylinder(4.5, 9.0);
        Cone cone = new Cone(6.0, 10.0);

        Shape[] shapeArray = {sphere, cylinder, cone};

        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}

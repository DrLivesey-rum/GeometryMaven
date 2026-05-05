package app;

import Utils.GeometryUtils;
import core.Circle;
import core.Triangle;
import core.Rectangle;
import threed.Cube;
import threed.Sphere;


public class App {
    public static void main(String[] args) {

        Circle circle = new Circle(5);
        System.out.printf("Circle: area=%.2f, perimeter=%.2f%n",
                circle.getArea(), circle.getPerimeter());

        Rectangle rect = new Rectangle(4, 7);
        System.out.printf("Rectangle: area=%.2f, perimeter=%.2f%n",
                rect.getArea(), rect.getPerimeter());

        Triangle tri = new Triangle(3, 4, 5);
        System.out.printf("Triangle: area=%.2f, perimeter=%.2f%n",
                tri.getArea(), tri.getPerimeter());

        double diameterCm = circle.getDiameter();
        System.out.printf("Circle diameter in inches: %.2f%n",
                GeometryUtils.cmToInches(diameterCm));

        Cube cube = new Cube(3);
        System.out.printf("Cube: volume=%.2f, surface area=%.2f%n",
                cube.getVolume(), cube.getSurfaceArea());

        Sphere sphere = new Sphere(2);
        System.out.printf("Sphere: volume=%.2f, surface area=%.2f%n",
                sphere.getVolume(), sphere.getSurfaceArea());
    }
}

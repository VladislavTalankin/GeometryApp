package org.flamingpie;

import org.flamingpie.geometry.GeometryUtils;
import org.flamingpie.geometry.shapes.Ellipse;
import org.flamingpie.geometry.shapes.Rectangle;
import org.flamingpie.geometry.shapes.Triangle;
import org.flamingpie.geometry.threeDimensionalShapes.Cube;
import org.flamingpie.geometry.threeDimensionalShapes.Sphere;

public class Main {

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(2, 3);
        System.out.println("Rectangle with sides a = " + rectangle.getA() + ", b = " + rectangle.getB());
        System.out.println("Area = " + rectangle.getArea());
        System.out.println("Perimeter = " + rectangle.getPerimeter());

        System.out.println();
        Triangle triangle = new Triangle(2, 3, 4);
        System.out.println("Triangle with sides a = " + triangle.getA() + ", b = " + triangle.getB() + ", c = " + triangle.getC());
        System.out.println("Area = " + triangle.getArea());
        System.out.println("Perimeter = " + triangle.getPerimeter());

        System.out.println();
        Ellipse circle = new Ellipse(5);
        System.out.println("Circle with radius = " + circle.getMajorSemiAxis());
        System.out.println("Area = " + circle.getArea());
        System.out.println("Perimeter = " + circle.getPerimeter());

        System.out.println();
        Rectangle square = new Rectangle(10);
        System.out.println("Circle with radius = "
                + circle.getMajorSemiAxis()
                + (GeometryUtils.isPossibleToInscribe(square, circle) ? " is possible to inscribe to " : " is impossible to inscribe to ")
                + "square with sides = " + square.getA());

        System.out.println();
        Cube cube = new Cube(8);
        System.out.println("Cube with sides a = " + cube.getA());
        System.out.println("Area = " + cube.getArea());
        System.out.println("Volume = " + cube.getVolume());

        System.out.println();
        Sphere sphere = new Sphere(15);
        System.out.println("Sphere with radius = " + sphere.getR());
        System.out.println("Area = " + sphere.getArea());
        System.out.println("Volume = " + sphere.getVolume());

    }
}
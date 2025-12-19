import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {

    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("C:\\Users\\samry\\IdeaProjects\\assignment1\\src\\source");
        Scanner scanner = new Scanner(file);

        Shape shape = new Shape();

        while (scanner.hasNextDouble()) {
            double x = scanner.nextDouble();
            double y = scanner.nextDouble();

            Point p = new Point(x, y);
            shape.addPoint(p);
        }

        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Average side: " + shape.getAverageSide());
        System.out.println("Longest side: " + shape.getLongest());
    }
}
